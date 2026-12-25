import csv
import math
from collections import defaultdict


def analyze_311(filepath):
    by_ward = defaultdict(list)
    all_days = []

    with open(filepath, mode="r", encoding="utf-8-sig") as f:
        for row in csv.DictReader(f):
            days = int(row["DaysToClose"])
            by_ward[row["Ward"]].append((row["Category"], days))
            all_days.append(days)

    mean = sum(all_days) / len(all_days)
    std_dev = math.sqrt(
        sum((d - mean) ** 2 for d in all_days) / len(all_days)
    )
    threshold = mean + std_dev

    print(f"=== Ottawa 311 Service Analyzer (N = {len(all_days)}) ===")
    print(f"Avg Resolution: {mean:.1f} days | Std Dev: {std_dev:.1f} days\n")

    for ward, items in by_ward.items():
        ward_avg = sum(d for _, d in items) / len(items)
        print(f"Ward: {ward} ({len(items)} requests, Avg: {ward_avg:.1f} days)")
        for cat, d in items:
            flag = " [DELAY ANOMALY]" if d > threshold else ""
            print(f"  - {cat}: {d} days{flag}")


if __name__ == "__main__":
    analyze_311("ottawa_311.csv")
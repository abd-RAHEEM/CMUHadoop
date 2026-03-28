# Insider Threat Activity Analysis

This project is a sample use case demonstrating how Hadoop and the MapReduce framework can be used for data analysis. 

## About the Project
The code provided (`ThreatDriver`, `ThreatMapper`, and `ThreatReducer`) serves as a sample application. It analyzes log files (like CSVs) to track and count the frequency of activities performed by individual users. By parsing the dataset and aggregating user actions, it acts as a foundational example for behavior tracking—which is a common first step in **Insider Threat Analysis**.

## Why Hadoop?
This minimal project perfectly illustrates how **Hadoop can be used for data analysis**, specifically emphasizing that **large files can be easily processed**. 

Key benefits demonstrated by this sample:
- **Massive Data Processing:** The MapReduce framework automatically handles data chunking and sorting, making it easy to process huge log and text files that are too large for standard scripts.
- **Distributed Power:** While this sample is currently configured to run seamlessly on a local machine (`mapreduce.framework.name` set to `local`), the exact same code can be distributed across a massive Hadoop cluster without any rewrites.
- **Efficient Aggregation:** It efficiently extracts specific fields from raw data and reduces them down to meaningful totals very fast.

## How It Works
1. **ThreatMapper:** Reads the raw log file line by line, ignores headers or malformed records, extracts the `user` identifier, and emits a count of `1` for that user.
2. **ThreatReducer:** Collects all the `1`s for every unique user and sums them up to calculate the user's total total number of activities.
3. **ThreatDriver:** Central configuration that binds the mapper and reducer, defines the input/output paths, and sets the MapReduce job to execute.

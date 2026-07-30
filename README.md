  # CSV Data Cleaner & Report Generator 

A java command line tool that cleans messy sales data and generates a summary 
business report, built to mirror the kind of data cleaning and reporting work done. 

## The problem 
Sales and order data exported from a different system is rarely consistent. A single data set might have: 
- Inconsistent name/ date formatting
- Accidental duplicate entries
- Extra whitespace from manual entry or export

If left unaddressed, this kind of mess leads to incorrect totals, broken reports and decisions based on bad data
This tool takes raw CSV and turns it into something reliable, while being transparent about what was wrong in the first place. 

## What it does 
1. **Reads** a raw sales CSV
2. **Cleans** each record:
- Trims stray whitespace
- Standardises name/region casing (`john smith` → `John Smith`)
- Standardises 3 different date formats into consistent format
- Flags missing values as 'MISSING' rather than silently dropping them or guessing them.

-  

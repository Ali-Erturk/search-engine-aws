\# Search Engine on AWS



Scalable text search service that indexes documents and exposes REST endpoints to retrieve results using keyword-based ranking.



---



\## Features



\- Indexes documents and builds an inverted index for fast keyword lookups

\- Supports search queries with simple keyword-based relevance scoring

\- Exposes REST APIs for indexing documents and retrieving search results

\- Designed for scalable deployment using AWS services (EC2, S3, Lambda)

\- Separates indexing and query logic for maintainability and extension

\- Structured to support future ranking improvements and analytics



---



\## Tech Stack



\- \*\*Language:\*\* Java

\- \*\*Cloud:\*\* AWS (EC2, S3, Lambda)

\- \*\*APIs:\*\* REST APIs

\- \*\*Search:\*\* Inverted index, keyword-based ranking

\- \*\*Tools:\*\* Git/GitHub



---



\## How It Works



1\. Documents are stored and managed as an indexable corpus

2\. An indexer parses documents and builds an inverted index

3\. The backend exposes REST endpoints to index and search documents

4\. Search queries are tokenized and matched against the inverted index

5\. Results are ranked using keyword-based scoring and returned to the client

6\. The architecture supports AWS-based scaling for indexing and query handling



---



\## Notes



\- AWS credentials and sensitive configuration are managed using environment variables

\- Secrets are excluded from version control

\- Designed for educational and portfolio demonstration purposes




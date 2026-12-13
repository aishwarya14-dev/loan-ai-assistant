## High Level Architecture

                        +----------------------+
                        |      React UI        |
                        +----------+-----------+
                                   |
                                   | HTTP
                                   |
                                   ▼
                     +-----------------------------+
                     |      AI Gateway             |
                     |-----------------------------|
                     | Chat Controller             |
                     | OpenAI Client               |
                     | MCP Client                  |
                     +-------------+---------------+
                                   |
                              MCP Protocol
                                   |
                                   ▼
                     +-----------------------------+
                     |       MCP Server            |
                     |-----------------------------|
                     | LoanAnalysisTools           |
                     | LoanStatisticsTools         |
                     | CustomerTools               |
                     +-------------+---------------+
                                   |
                               REST Client
                                   |
                                   ▼
                     +-----------------------------+
                     |     Loan Rule Engine        |
                     |-----------------------------|
                     | Existing REST APIs          |
                     | Rule Evaluation             |
                     | Loan Services               |
                     | Analytics                   |
                     +-------------+---------------+
                                   |
                                   ▼
                               PostgreSQL
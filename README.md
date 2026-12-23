# ICS1612-Big-Data-Laboratory

## 1. Using Hadoop
  ### Word count: Counts the number of each word in any text file.
  ### First char count: Same as before, but for each first letter of each word
  ### Inverted index: Given any text file, it builds an inverted index.
  ### Log parser:
    #### For any given file with log records like:
      10.223.157.186 - - [15/Jul/2022:14:58:59 -0700] “GET / HTTP/1.1” 403 202
    #### It first filters those whose status code is not 2XX.
    #### Then, count the number of requests for each URL. Then, count the number of requests
      for each month for 2022. Finally, the count of requests for each hour for the year 2022.
  ### Bakery
    #### Given a dataset which consists of the following files:
    #### customers.csv: information about the bakery’s customers
    #### goods.csv: information about the baked goods offered for sale by the bakery.
    #### items.csv: itemized receipt information for purchases
    #### reciepts.csv: general receipt information for purchases
    #### We count the total amount of money spent by each user, which users have bought more
      than once per day, the list of those dates and the total number of units sold for each
      product.
## 2. Using Spark:
  ### Importing and viewing a dataset using PySpark.
  ### Data cleaning and preprocessing using PySpark.
  ### Using SparkSQL to run SQL-like queries on the dataset.
  ### Calculating various statistics, such as sum, average, and count.
  ### Grouping and aggregating data based on specific attributes.
  ### Creating temporary tables and views in SparkSQL.
## 3. Explore the Data Lake with Azure Synapse Serverless SQL and Spark
## 4. Develop an application for the following concepts, i) fraud detection, ii) digital asset management
  using GraphDB and Redis.
## 5. Develop an application for the bi-cycle rental system in a universityusing MongoDB.
## 6. Develop a simple project using Cassandra Cloud Database Management System.

import org.apache.spark.sql.{SparkSession, DataFrame}

object SparkSupport {

  lazy val spark: SparkSession =
    SparkSession.builder()
      .appName("Spark Essentials")
      .master("local[*]")
      .config("spark.sql.parquet.compression.codec", "uncompressed")
      .getOrCreate()


  def loadJson(path: String): DataFrame =
    spark.read
      .option("inferSchema", "true")
      .json(s"src/main/resources/data/$path")

  def loadCsv(path: String, sep: String = ","): DataFrame =
    spark.read
      .option("inferSchema", "true")
      .option("header", "true")
      .option("sep", sep)
      .option("nullValue", "")
      .csv(s"src/main/resources/data/$path")

  def loadParquet(path: String) : DataFrame =
    spark.read
      .parquet(s"src/main/resources/data/$path")

  val driver = "org.postgresql.Driver"
  val url = "jdbc:postgresql://localhost:5432/rtjvm"
  val user = "docker"
  val password = "docker"

  def loadTable(tableName: String, schema: String = "public"): DataFrame =
    spark.read
      .format("jdbc")
      .option("driver", driver)
      .option("url", url)
      .option("user", user)
      .option("password", password)
      .option("dbtable", s"$schema.$tableName")
      .load()

  def readFromSocket(port: Int) : DataFrame =
    // reading a DF
    spark.readStream
      .format("socket")
      .option("host", "localhost")
      .option("port", port)
      .load()


}

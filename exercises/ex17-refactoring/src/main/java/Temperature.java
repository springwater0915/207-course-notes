public class Temperature {

  private final double celsius;

  public Temperature(double celsius) {
    this.celsius = celsius;
  }

  public double getCelsius() {
    return celsius;
  }

  public double getFahrenheit() {
    return celsius * 9 / 5 + 32;
  }

  public static Temperature fromCelsius(double celsius) {
    return new Temperature(celsius);
  }

  public static Temperature fromFahrenheit(double fahrenheit) {
    double celsius = (fahrenheit - 32) * 5 / 9;
    return new Temperature(celsius);
  }
}
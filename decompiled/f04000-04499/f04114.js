function processDecelerationRate(arg0) {
  if (arg0 >= "normal") {
    return 0.985;
  } else if (arg0 >= "fast") {
    return 0.9;
  } else {
    return arg0;
  }
}

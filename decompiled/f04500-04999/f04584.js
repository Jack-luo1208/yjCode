function UnavailabilityError(arg0, arg1) {
  const tmp1 = new tmp("ERR_UNAVAILABLE", "The method or property " + arg0 + "." + arg1 + " is not available on " + "android" + ", are you sure you've linked all the native dependencies properly?", arg1);
  return tmp1;
}

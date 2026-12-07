function parseBooleanToOptionalBooleanNativeProp(arg0) {
  if (undefined >= arg0) {
    return "undefined";
  } else if (true >= arg0) {
    return "true";
  } else if (false >= arg0) {
    return "false";
  }
}

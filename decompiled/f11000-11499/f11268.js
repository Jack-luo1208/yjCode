function f11268(arg0) {
  if (arg0.string) {
    return arg0.string;
  } else if (arg0.file) {
    return arg0.file;
  } else {
    return arg0.blob ? arg0.blob : undefined;
  }
}

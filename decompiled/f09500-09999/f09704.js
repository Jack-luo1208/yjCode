function f9704(arg0) {
  let includes;
  try {
    includes = arg0.includes;
  } catch (e) {
    return includes("+middleware");
  }
}

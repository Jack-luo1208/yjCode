function normalizeColorObject(arg0) {
  if ("resource_paths" in arg0) {
    return arg0;
  } else {
    return null;
  }
}

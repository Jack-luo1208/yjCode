function removeFileSystemDots(arg0) {
  return arg0.replace(/^(?:\.\.?\/)+/g, "");
}

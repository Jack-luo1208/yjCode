function removeSupportedExtensions(arg0) {
  return arg0.replace(/(\+api)?\.[jt]sx?$/g, "");
}

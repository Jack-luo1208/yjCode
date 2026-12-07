function getNameFromFilePath(arg0) {
  const str = arg0.replace(/^(?:\.\.?\/)+/g, "");
  return str.replace(/(\+api)?\.[jt]sx?$/g, "");
}

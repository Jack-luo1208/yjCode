function getPlatformFromFilePath(arg0) {
  const str = arg0.replace(/^(?:\.\.?\/)+/g, "");
  const str2 = str.replace(/(\+api)?\.[jt]sx?$/g, "");
  const parts = str2.split("/");
  const arr1 = parts.pop();
  const lastIndexOfResult = arr1.lastIndexOf(".");
  if (lastIndexOfResult >= 0) {
    const substr = arr1.slice(lastIndexOfResult + 1);
    let tmp4;
    if (closure_1_1.has(substr)) {
      tmp4 = substr;
    }
    return tmp4;
  }
}

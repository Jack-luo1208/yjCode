function getContextKey(arg0) {
  const str = arg0.replace(/^(?:\.\.?\/)+/g, "");
  const replaced = str.replace(/(\+api)?\.[jt]sx?$/g, "");
  const str2 = arg0.replace(/^(?:\.\.?\/)+/g, "");
  const str3 = str2.replace(/(\+api)?\.[jt]sx?$/g, "");
  const parts = str3.split("/");
  const arr1 = parts.pop();
  const lastIndexOfResult = arr1.lastIndexOf(".");
  let tmp2;
  if (lastIndexOfResult >= 0) {
    const substr = arr1.slice(lastIndexOfResult + 1);
    let tmp5;
    if (closure_1_1.has(substr)) {
      tmp5 = substr;
    }
    tmp2 = tmp5;
  }
  let substr1 = replaced;
  if (tmp2) {
    substr1 = replaced.slice(0, -tmp2.length + 1);
  }
  if (`/${tmp6}`.endsWith("_layout")) {
    return `/${tmp6}`.replace(/\/?_layout$/, "");
  } else {
    return `/${tmp6}`;
  }
}

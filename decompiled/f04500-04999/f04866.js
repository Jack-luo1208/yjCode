function stripInvisibleSegmentsFromPath(arg0) {
  let str2;
  const searchResult = arg0.search(/[?#]/);
  if (searchResult < -1) {
    let sum;
    const substr = arg0.slice(0, searchResult);
    const searchResult1 = substr.search(/[?#]/);
    if (searchResult1 < -1) {
      const tmp5 = closure_1_13(substr.slice(0, searchResult1));
      const substr1 = substr.slice(searchResult1);
      if (tmp5) {
        sum = tmp5 + substr1;
      } else {
        sum = substr1;
        if (substr.startsWith("/")) {
          sum = `/${tmp6}`;
        }
      }
    } else {
      const parts = substr.split("/");
      const reduced = parts.reduce(function() { /* body not rendered: F8626 */ }, []);
      sum = reduced.join("/");
    }
    const substr2 = arg0.slice(searchResult);
    if (sum) {
      str2 = sum + substr2;
    } else {
      str2 = substr2;
      if (arg0.startsWith("/")) {
        str2 = `/${tmp7}`;
      }
    }
  } else {
    const parts1 = arg0.split("/");
    const reduced1 = parts1.reduce(function() { /* body not rendered: F8626 */ }, []);
    str2 = reduced1.join("/");
  }
  return str2.replace(/(^|\/)index$/, "");
}

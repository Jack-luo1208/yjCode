function parsePickFileOptions(arg0, arg1) {
  let obj4;
  try {
    if (typeof arg0 === "object") {
      const obj1 = { options: null, usingOldAPI: false };
      obj1.options = arg0;
      return obj1;
    } else {
      obj4 = { options: null, usingOldAPI: null };
    }
  } catch (e) {
    const obj = { initialUri: null, mimeTypes: null, multipleFiles: false };
    obj.initialUri = arg0;
    obj.mimeTypes = arg1;
    obj4[0] = obj;
    let tmp2 = arg1 !== undefined;
    if (!tmp2) {
      tmp2 = typeof arg0 === "string";
    }
    obj4[1] = tmp2;
    return obj4;
  }
}

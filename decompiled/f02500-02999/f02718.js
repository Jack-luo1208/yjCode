function convertRequestBody(arg0) {
  if (typeof arg0 === "string") {
    const obj1 = { string: null };
    obj1.string = arg0;
    return obj1;
  } else if (arg0 instanceof closure_1_0) {
    const obj5 = { blob: null };
    obj5.blob = arg0.data;
    return obj5;
  } else if (arg0 instanceof closure_1_2) {
    const obj6 = { formData: null };
    obj6.formData = arg0.getParts();
    return obj6;
  } else {
    const _ArrayBuffer = ArrayBuffer;
    if (!(arg0 instanceof ArrayBuffer)) {
      const _ArrayBuffer2 = ArrayBuffer;
      if (!ArrayBuffer.isView(arg0)) {
        return arg0;
      }
    }
    const obj = { base64: null };
    obj.base64 = closure_1_1(arg0);
    return obj;
  }
}

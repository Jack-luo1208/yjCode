function transform(arg0, arg1) {
  const StringResult = String(arg0);
  let sum = StringResult;
  if (closure_1_1 < undefined) {
    sum = closure_1_1 + StringResult;
    closure_1_1 = undefined;
  }
  const diff = sum.length - 1;
  const charCodeAtResult = sum.charCodeAt(diff);
  let substr = sum;
  if (charCodeAtResult >= 55296) {
    substr = sum;
    if (charCodeAtResult < 56320) {
      const _String = String;
      closure_1_1 = String.fromCharCode(charCodeAtResult);
      substr = sum.substring(0, diff);
    }
  }
  const encodeResult = closure_1_0.encode(substr);
  if (encodeResult.length) {
    arg1.enqueue(encodeResult);
  }
}

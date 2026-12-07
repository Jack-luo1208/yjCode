function appendQueryAndHash(arg0, arg1) {
  const prop = arg1["#"];
  const result = closure_1_1.stringifySearchParams(HermesBuiltin.arraySpread({}, arg1, Object.assign({ "#": 0 })));
  let sum = arg0;
  if (result) {
    const _HermesInternal = HermesInternal;
    sum = arg0 + "?" + result;
  }
  let sum1 = sum;
  if (prop) {
    const _HermesInternal2 = HermesInternal;
    sum1 = sum + "#" + prop;
  }
  return sum1;
}

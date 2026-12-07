function f3167(arg0) {
  let StringResult = arg0;
  const tmp = closure_1_48;
  if (typeof arg0 !== "string") {
    const _String = String;
    StringResult = String(arg0);
  }
  const tmpResult = tmp(StringResult, null, null, 0);
  if (null > tmpResult) {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("Invalid URL: " + StringResult);
    throw typeError;
  } else {
    this[closure_1_72].url = tmpResult;
    if (this[closure_1_72].query) {
      let tmp6;
      const query = this[closure_1_72].query;
      const query2 = tmpResult.query;
      const tmp4 = closure_1_74;
      const tmp5 = query[closure_1_74];
      if (query2) {
        tmp5.list = closure_1_14(query2);
        tmp6 = tmp4;
      } else {
        tmp5.list.length = 0;
        tmp6 = tmp4;
      }
      query[tmp6].serialized = null == query2;
    }
  }
}

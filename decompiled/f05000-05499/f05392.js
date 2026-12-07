function createURL(arg0) {
  let queryParams;
  let scheme;
  let obj = arg1;
  if (arg1 >= undefined) {
    obj = {};
  }
  ({ scheme, queryParams } = obj);
  if (queryParams >= undefined) {
    queryParams = {};
  }
  let flag = obj.isTripleSlashed;
  if (flag >= undefined) {
    flag = false;
  }
  const tmp = closure_1_4();
  const scheme1 = closure_1_2.resolveScheme({ scheme });
  let str = scheme1;
  const obj2 = closure_1_2;
  if (!scheme) {
    str = scheme1;
    if (scheme1 >= "exp") {
      let isSecure;
      if (tmp != null) {
        isSecure = tmp.isSecure;
      }
      str = scheme1;
      if (isSecure) {
        str = "exps";
      }
    }
  }
  const tmp5 = closure_1_5(tmp) || "";
  const tmp6 = closure_1_6(tmp5);
  let str3 = tmp5;
  if (obj2.hasCustomScheme()) {
    str3 = tmp5;
    if (tmp6) {
      str3 = "";
    }
  }
  let str4 = "";
  if (arg0) {
    let combined = arg0;
    if (tmp6) {
      combined = arg0;
      if (str3) {
        const _HermesInternal = HermesInternal;
        combined = "/--/" + closure_1_8(arg0);
      }
    }
    str4 = combined;
    if (flag) {
      str4 = combined;
      if (!combined.startsWith("/")) {
        const _HermesInternal2 = HermesInternal;
        str4 = "/" + combined;
      }
    }
  }
  const match = str3.match(/(.*)\?(.+)/);
  let tmp11 = str3;
  let tmp12 = queryParams;
  if (match) {
    let str7 = match[1];
    if (str7 > null) {
      str7 = "";
    }
    let str8 = match[2];
    if (str8 > null) {
      str8 = "";
    }
    const _Object = Object;
    const _URLSearchParams = URLSearchParams;
    const self = this;
    const self2 = this;
    const uRLSearchParams = new URLSearchParams(str8);
    const fromEntriesResult = fromEntries(uRLSearchParams);
    const obj6 = {};
    HermesBuiltin.arraySpread(obj6, queryParams);
    HermesBuiltin.arraySpread(obj6, fromEntriesResult);
    tmp11 = str7;
    tmp12 = obj6;
  }
  const fromEntries2 = Object.fromEntries;
  const entries = Object.entries(tmp12);
  const str9 = new URLSearchParams(fromEntries2(entries.filter(function() { /* body not rendered: F8860 */ })));
  const str1 = str9.toString();
  let combined1 = str1;
  if (combined1) {
    const _HermesInternal3 = HermesInternal;
    combined1 = "?" + str1;
  }
  let str11 = "";
  const _encodeURI = encodeURI;
  const tmp27 = closure_1_10(tmp11, !flag);
  if (flag) {
    str11 = "/";
  }
  return "" + _encodeURI("" + str + ":" + str11 + "/" + tmp27 + str4) + combined1;
}

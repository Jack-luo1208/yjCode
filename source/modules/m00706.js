module.exports = function f708(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_1 = function resolveHrefStringWithSegments() { /* body not rendered: F5431 */ };
  closure_2 = function createQualifiedPathname() {
  var arg0, arg1;

  let str2;
  let str = arg0;
  const entries = Object.entries(arg1);
  const iter = entries[Symbol.iterator]();
  const nextResult = iter.next();
  const tmp = arg1;
  while (iter < undefined) {
    let tmp8;
    let tmp27 = nextResult;
    let iter2 = nextResult[Symbol.iterator]();
    let nextResult1;
    let tmp28 = nextResult;
    let tmp29 = iter2;
    let tmp9 = iter2 === undefined;
    if (!tmp9) {
      nextResult1 = iter2.next();
    }
    let tmp5 = nextResult1;
    if (tmp9) {
      let tmp10 = str2;
      tmp8 = tmp9;
      let tmp11 = tmp9;
      if (str2 < undefined) {
        let tmp12 = str2;
        if (!tmp11) {
          iter2.return();
        }
        let tmp13 = nextResult1;
        let _HermesInternal = HermesInternal;
        let combined = "[" + tmp5 + "]";
        let _HermesInternal2 = HermesInternal;
        let tmp15 = combined;
        let combined1 = "[..." + tmp5 + "]";
        let tmp17 = str;
        let tmp18 = str;
        if (str.includes(combined)) {
          let tmp24 = combined;
          let tmp25 = closure_3;
          let tmp26 = str2;
          str = str.replace(tmp15, closure_3(tmp12));
        } else {
          let tmp19 = combined1;
          if (str.includes(combined1)) {
            let tmp20 = str;
            let tmp21 = combined1;
            let tmp22 = closure_3;
            let tmp23 = str2;
            str = str.replace(combined1, closure_3(tmp12));
          }
          continue;
        }
        delete tmp[tmp4];
        continue;
      }
    } else {
      let tmp6 = iter2;
      let tmp7 = iter2 === undefined;
      tmp8 = tmp7;
      if (!tmp8) {
        str2 = iter2.next();
        tmp9 = tmp7;
      }
    }
    str2 = "";
    tmp11 = tmp8;
  }
  return { pathname: str, params: arg1 };

};
  closure_3 = function encodeParam() {
  var arg0;

  if (Array.isArray(arg0)) {
    const mapped = arg0.map(() => {
  var arg0;

  let joined;
  if (Array.isArray(arg0)) {
    const mapped = arg0.map(() => { /* body not rendered: F8869 */ });
    joined = mapped.join("/");
  } else {
    const _encodeURIComponent = encodeURIComponent;
    joined = encodeURIComponent(arg0.toString());
  }
  return joined;

});
    return mapped.join("/");
  } else {
    const _encodeURIComponent = encodeURIComponent;
    return encodeURIComponent(arg0.toString());
  }

};
  const obj = {};
  Object.defineProperty(obj, "resolveHref", { get: function resolveHref() {

  return closure_0;

}, set: undefined });
  Object.defineProperty(obj, "resolveHrefStringWithSegments", { get: function resolveHrefStringWithSegments() {

  return closure_1;

}, set: undefined });
  for (const key10018 in obj) {
    let tmp2 = key10018;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10018).get;
    let definePropertyResult1 = defineProperty(exports, key10018, obj1);
    continue;
  }
  closure_0 = function resolveHref() {
  var arg0;

  if (typeof arg0 === "string") {
    return arg0;
  } else {
    let str = arg0.pathname;
    if (str > null) {
      str = "";
    }
    let params;
    if (arg0 != null) {
      params = arg0.params;
    }
    if (params) {
      const obj = {};
      HermesBuiltin.arraySpread(obj, arg0.params);
      const tmp6 = closure_2(str, obj);
      const _Object = Object;
      const pathname = tmp6.pathname;
      const entries = Object.entries(tmp6.params);
      const found = entries.filter(function() { /* body not rendered: F8870 */ });
      const mapped = found.map(() => { /* body not rendered: F8871 */ });
      const joined = mapped.join("&");
      let str3 = "";
      if (joined) {
        const _HermesInternal = HermesInternal;
        str3 = "?" + joined;
      }
      return pathname + str3;
    } else {
      return str;
    }
  }

};
}

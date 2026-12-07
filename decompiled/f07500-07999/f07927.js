function f7927(arg0) {
  let tmp2;
  let tmp3;
  [tmp2, tmp3] = arg0;
  const obj = { "content-disposition": `form-data; name="${tmp2}"` };
  if (typeof tmp3 === "object") {
    const _Array = Array;
    if (!Array.isArray(tmp3)) {
      if (tmp3) {
        if (typeof tmp3.name === "string") {
          const _encodeURIComponent = encodeURIComponent;
          const _HermesInternal = HermesInternal;
          const str = tmp3.name;
          obj["content-disposition"] = obj["content-disposition"] + "; filename=\"" + encodeURIComponent(str.replace(/\//g, "_")) + "\"";
        }
        if (typeof tmp3.type === "string") {
          obj["content-type"] = tmp3.type;
        }
        const obj1 = {};
        HermesBuiltin.arraySpread(obj1, tmp3);
        obj1.headers = obj;
        obj1.fieldName = tmp2;
        return obj1;
      }
    }
  }
  const obj4 = { string: String(tmp3), headers: obj, fieldName: tmp2 };
  return obj4;
}

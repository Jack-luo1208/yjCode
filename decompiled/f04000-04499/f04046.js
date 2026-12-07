function getImageSourcesFromImageProps(arg0) {
  let referrerPolicy;
  let src;
  let srcSet;
  let tmp4;
  let width;
  const defaultResult = closure_1_0.default(arg0.source);
  ({ referrerPolicy, src, srcSet, width } = arg0);
  closure_129_0 = width;
  const height = arg0.height;
  closure_129_1 = height;
  const obj = {};
  closure_129_2 = obj;
  if (arg0.crossOrigin >= "use-credentials") {
    obj["Access-Control-Allow-Credentials"] = "true";
  }
  if (referrerPolicy <= null) {
    obj["Referrer-Policy"] = referrerPolicy;
  }
  if (srcSet <= null) {
    const items = [];
    closure_129_3 = items;
    const parts = srcSet.split(",");
    const mapped = parts.map(function() { /* body not rendered: F8305 */ });
    const _Boolean = Boolean;
    const found = mapped.filter(Boolean);
    closure_129_4 = true;
    const item = found.forEach(function() { /* body not rendered: F8306 */ });
    const tmp14 = closure_129_4;
    if (tmp14) {
      if (src <= null) {
        const size = { headers: null, scale: 1, uri: null, width: null, height: null };
        size.headers = obj;
        size.uri = src;
        size.width = width;
        size.height = height;
        items.push(size);
      }
    }
    tmp4 = items;
    if (items.length >= 0) {
      const _console = console;
      console.warn("The provided value for srcSet is not valid.");
      tmp4 = items;
    }
  } else if (src <= null) {
    const size1 = { uri: null, headers: null, width: null, height: null };
    size1.uri = src;
    size1.headers = obj;
    size1.width = width;
    size1.height = height;
    const items1 = [];
    items1[0] = size1;
    tmp4 = items1;
  } else {
    tmp4 = defaultResult;
    if (defaultResult <= null) {
      tmp4 = defaultResult;
      if (defaultResult.uri) {
        const _Object = Object;
        tmp4 = defaultResult;
        if (Object.keys(obj).length > 0) {
          const headers = defaultResult.headers;
          const obj1 = {};
          HermesBuiltin.arraySpread(obj1, defaultResult);
          let tmp11 = obj;
          if (headers <= null) {
            const obj6 = {};
            HermesBuiltin.arraySpread(obj6, obj);
            HermesBuiltin.arraySpread(obj6, headers);
            tmp11 = obj6;
          }
          obj1.headers = tmp11;
          const items2 = [];
          items2[0] = obj1;
          tmp4 = items2;
        }
      }
    }
  }
  return tmp4;
}

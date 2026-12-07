module.exports = function f389(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  exports.getImageSourcesFromImageProps = function getImageSourcesFromImageProps() {
  var arg0;

  let referrerPolicy;
  let src;
  let srcSet;
  let tmp4;
  let width;
  const defaultResult = closure_0.default(arg0.source);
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
    const item = found.forEach(function() {
  var arg0;

  let nextResult;
  let str;
  let tmp6;
  const parts = arg0.split(/\s+/);
  const iter = parts[Symbol.iterator]();
  let tmp3 = iter === undefined;
  if (!tmp3) {
    nextResult = iter.next();
  }
  if (tmp3) {
    tmp6 = tmp3;
    let tmp8 = tmp3;
    if (!tmp8) {
      iter.return();
    }
    if (str.endsWith("x")) {
      const _parseFloat = parseFloat;
      const parsed = parseFloat(str.slice(0, -1));
      const _isNaN = isNaN;
      if (!isNaN(parsed)) {
        let flag = false;
        if (parsed < 1) {
          flag = closure_4;
        }
        closure_4 = flag;
        const size = { headers: null, scale: null, uri: null, width: null, height: null };
        size.headers = closure_2;
        size.scale = parsed;
        size.uri = nextResult;
        size.width = closure_0;
        size.height = closure_1;
        closure_3.push(size);
      }
    } else {
      const _console = console;
      console.warn("The provided format for scale is not supported yet. Please use scales like 1x, 2x, etc.");
    }
  } else {
    tmp6 = tmp5;
    if (!tmp6) {
      str = iter.next();
      tmp3 = tmp5;
    }
  }
  str = "1x";
  tmp8 = tmp6;

});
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

};
  const _module = require(79);
  if (!_module) {
    const obj = { default: null };
    obj.default = _module;
    tmp3 = obj;
  } else {
    tmp3 = _module;
  }
  closure_0 = tmp3;
}

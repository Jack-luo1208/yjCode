module.exports = function f1135(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_2 = function uriObjectToString() { /* body not rendered: F7386 */ };
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "PathUtilities", obj);
  const _module = require(1134);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj1 = {};
    closure_129_1 = obj1;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
      const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10903 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(1135);
  class PathUtilities {
    static join() {
      applyResult = HermesBuiltin.apply(0);
      mapped = applyResult.map(closure_1_2);
      iter = mapped[Symbol.iterator]();
      nextResult = iter.next();
      tmp4 = iter === undefined;
      if (tmp4) {
        str = "";
      } else {
        str = nextResult;
      }
      items = [];
      num = 0;
      if (!tmp4) {
        tmp5 = mapped;
        tmp6 = iter;
        tmp7 = num;
        while (iter !== undefined) {
          items[num] = iter.next();
          num = num + 1;
          continue;
        }
      }
      tmp8 = closure_1_1;
      str2 = closure_1_1.asUrl(str);
      tmp9 = closure_1_0;
      join = closure_1_0.join;
      items1 = [];
      if (str2) {
        items1[0] = str2.pathname;
        tmp15 = items1;
        num3 = 1;
        applyArgumentsResult = HermesBuiltin.applyArguments(items.map(tmp8.encodeURLChars), 1);
        tmp17 = join;
        tmp18 = items1;
        tmp19 = tmp9;
        str2.pathname = HermesBuiltin.applyWithNewTarget(items1, tmp9);
        return str2.toString();
      } else {
        items1[0] = str;
        tmp10 = items1;
        num2 = 1;
        applyArgumentsResult1 = HermesBuiltin.applyArguments(items.map(tmp8.encodeURLChars), 1);
        tmp12 = join;
        tmp13 = items1;
        tmp14 = tmp9;
        return HermesBuiltin.applyWithNewTarget(items1, tmp9);
      }
    }
    static relative(global, require) {
      uri = global;
      if (typeof global !== "string") {
        uri = global.uri;
      }
      uri2 = require;
      if (typeof require !== "string") {
        uri2 = require.uri;
      }
      obj = closure_1_1;
      if (closure_1_1.isUrl(uri)) {
        pathname = obj.asUrl(uri).pathname;
      }
      if (obj.isUrl(uri2)) {
        pathname2 = obj.asUrl(uri2).pathname;
      }
      return closure_1_0.relative(uri, uri2);
    }
    static isAbsolute(global) {
      uri = global;
      if (typeof global !== "string") {
        uri = global.uri;
      }
      if (closure_1_1.isUrl(uri)) {
        flag = true;
        return true;
      } else {
        tmp = closure_1_0;
        return closure_1_0.isAbsolute(uri);
      }
    }
    static normalize(global) {
      uri = global;
      if (typeof global !== "string") {
        uri = global.uri;
      }
      obj = closure_1_1;
      str = closure_1_1.asUrl(closure_1_1.encodeURLChars(uri));
      if (str) {
        tmp2 = closure_1_0;
        tmp3 = globalThis;
        _decodeURIComponent = decodeURIComponent;
        str.pathname = obj.encodeURLChars(closure_1_0.normalize(decodeURIComponent(str.pathname)));
        return str.toString();
      } else {
        tmp = closure_1_0;
        return closure_1_0.normalize(uri);
      }
    }
    static dirname(global) {
      uri = global;
      if (typeof global !== "string") {
        uri = global.uri;
      }
      obj = closure_1_1;
      str = closure_1_1.asUrl(uri);
      if (str) {
        tmp2 = closure_1_0;
        tmp3 = globalThis;
        _decodeURIComponent = decodeURIComponent;
        str.pathname = obj.encodeURLChars(closure_1_0.dirname(decodeURIComponent(str.pathname)));
        return str.toString();
      } else {
        tmp = closure_1_0;
        return closure_1_0.dirname(uri);
      }
    }
    static basename(global, require) {
      try {
        tmp = global;
        uri = global;
      } catch (e) {
        uri = global.uri;
      }
      asUrlResult = closure_1_1.asUrl(uri);
      tmp3 = closure_1_0;
      basename = closure_1_0.basename;
      if (asUrlResult) {
        tmp5 = globalThis;
        _decodeURIComponent = decodeURIComponent;
        return basename(decodeURIComponent(asUrlResult.pathname));
      } else {
        tmp4 = require;
        return basename(uri, require);
      }
    }
    static extname(global) {
      uri = global;
      if (typeof global !== "string") {
        uri = global.uri;
      }
      asUrlResult = closure_1_1.asUrl(uri);
      tmp2 = closure_1_0;
      extname = closure_1_0.extname;
      if (asUrlResult) {
        tmp3 = globalThis;
        _decodeURIComponent = decodeURIComponent;
        return extname(decodeURIComponent(asUrlResult.pathname));
      } else {
        return extname(uri);
      }
    }
    static parse(global) {
      uri = global;
      if (typeof global !== "string") {
        uri = global.uri;
      }
      asUrlResult = closure_1_1.asUrl(uri);
      tmp2 = closure_1_0;
      parse = closure_1_0.parse;
      if (asUrlResult) {
        tmp3 = globalThis;
        _decodeURIComponent = decodeURIComponent;
        return parse(decodeURIComponent(asUrlResult.pathname));
      } else {
        return parse(uri);
      }
    }
  }
  closure_3 = PathUtilities;
}

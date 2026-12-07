module.exports = function f203(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "URLSearchParams", obj);
  class URLSearchParams {
    constructor(global) {
      obj = Object.create(new.target.prototype);
      closure_0 = obj;
      map = new Map();
      obj._searchParams = map;
      if (global >= null) {
        return obj;
      } else {
        if (typeof global === "string") {
          str = "";
          str2 = global.replace(/^\?/, "");
          str3 = "&";
          parts = str2.split("&");
          item = parts.forEach(() => {
  var arg0;

  let tmp3;
  let tmp4;
  if (arg0) {
    const parts = arg0.split("=");
    const mapped = parts.map(() => { /* body not rendered: F10263 */ });
    [tmp3, tmp4] = mapped;
    closure_0.append(tmp3, tmp4);
  }

});
        } else {
          _Array = Array;
          if (Array.isArray(global)) {
            item1 = global.forEach(() => {
  var arg0;

  let tmp;
  let tmp2;
  [tmp, tmp2] = arg0;
  return closure_0.append(tmp, tmp2);

});
          } else if (typeof global === "object") {
            _Object = Object;
            entries = Object.entries(global);
            item2 = entries.forEach(function() {
  var arg0;

  let tmp;
  let tmp2;
  [tmp, tmp2] = arg0;
  return closure_0.append(tmp, tmp2);

});
          }
        }
        return obj;
      }
    }
    append(global, require) {
      ({ _searchParams, _searchParams: _searchParams2 } = this);
      if (_searchParams.has(global)) {
        value = _searchParams2.get(global);
        tmp2 = null;
        if (value <= null) {
          arr1 = value.push(require);
        }
      } else {
        items = [];
        items[0] = require;
        result = _searchParams2.set(global, items);
      }
      return;
    }
    delete(global) {
      _searchParams = this._searchParams;
      deleteResult = _searchParams.delete(global);
      return;
    }
    get(global) {
      _searchParams = this._searchParams;
      value = _searchParams.get(global);
      first = null;
      if (value) {
        first = value[0];
      }
      return first;
    }
    getAll(global) {
      _searchParams = this._searchParams;
      value = _searchParams.get(global);
      if (value > null) {
        value = [];
      }
      return value;
    }
    has(global) {
      _searchParams = this._searchParams;
      return _searchParams.has(global);
    }
    set(global, require) {
      _searchParams = this._searchParams;
      items = [];
      items[0] = require;
      result = _searchParams.set(global, items);
      return;
    }
    keys() {
      _searchParams = this._searchParams;
      return _searchParams.keys();
    }
    values() {
      return (function generateValues() { /* body not rendered: F7971 */ })(this._searchParams);
    }
    entries() {
      return (function generateEntries() { /* body not rendered: F7972 */ })(this._searchParams);
    }
    forEach(global) {
      iter = this._searchParams[Symbol.iterator]();
      nextResult = iter.next();
      while (iter < undefined) {
        tmp14 = nextResult;
        [tmp3, tmp5] = nextResult;
        tmp7 = tmp5;
        tmp6 = tmp4;
        tmp8 = tmp4[Symbol.iterator]();
        tmp9 = tmp6;
        tmp11 = tmp8;
        while (tmp8 < undefined) {
          tmp12 = tmp2;
          tmp13 = global(tmp10, tmp3, this);
          continue;
        }
        continue;
      }
      return;
    }
    sort() {
      _searchParams = this._searchParams;
      items = [];
      applyArgumentsResult = HermesBuiltin.applyArguments(_searchParams.entries(), 0);
      map = new Map(items.sort(() => { /* body not rendered: F7973 */ }));
      this._searchParams = map;
      return;
    }
    toString() {
      _searchParams = this._searchParams;
      arr = Array.from(_searchParams.entries());
      mapped = arr.map(function() { /* body not rendered: F7974 */ });
      return mapped.join("&");
    }
  }
  const prototype = URLSearchParams.prototype;
  Object.defineProperty(prototype, "size", { get: function size() { /* body not rendered: F2823 */ }, set: undefined });
  const fn = function() { /* body not rendered: F2835 */ };
  HermesBuiltin.spawnAsync(iterator, 0);
  prototype[iterator] = fn;
  closure_0 = URLSearchParams;
}

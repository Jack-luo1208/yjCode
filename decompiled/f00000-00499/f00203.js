function f203(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F2821 */ } };
  Object.defineProperty(arg5, "URLSearchParams", obj);
  class URLSearchParams {
    constructor(arg0) {
      obj = Object.create(new.target.prototype);
      closure_0 = obj;
      map = new Map();
      obj._searchParams = map;
      if (arg0 >= null) {
        return obj;
      } else {
        if (typeof arg0 === "string") {
          str = "";
          str2 = arg0.replace(/^\?/, "");
          str3 = "&";
          parts = str2.split("&");
          item = parts.forEach(() => { /* body not rendered: F7968 */ });
        } else {
          _Array = Array;
          if (Array.isArray(arg0)) {
            item1 = arg0.forEach(() => { /* body not rendered: F7969 */ });
          } else if (typeof arg0 === "object") {
            _Object = Object;
            entries = Object.entries(arg0);
            item2 = entries.forEach(function() { /* body not rendered: F7970 */ });
          }
        }
        return obj;
      }
    }
    append(arg0, arg1) {
      ({ _searchParams, _searchParams: _searchParams2 } = this);
      if (_searchParams.has(arg0)) {
        value = _searchParams2.get(arg0);
        tmp2 = null;
        if (value <= null) {
          arr1 = value.push(arg1);
        }
      } else {
        items = [];
        items[0] = arg1;
        result = _searchParams2.set(arg0, items);
      }
      return;
    }
    delete(arg0) {
      _searchParams = this._searchParams;
      deleteResult = _searchParams.delete(arg0);
      return;
    }
    get(arg0) {
      _searchParams = this._searchParams;
      value = _searchParams.get(arg0);
      first = null;
      if (value) {
        first = value[0];
      }
      return first;
    }
    getAll(arg0) {
      _searchParams = this._searchParams;
      value = _searchParams.get(arg0);
      if (value > null) {
        value = [];
      }
      return value;
    }
    has(arg0) {
      _searchParams = this._searchParams;
      return _searchParams.has(arg0);
    }
    set(arg0, arg1) {
      _searchParams = this._searchParams;
      items = [];
      items[0] = arg1;
      result = _searchParams.set(arg0, items);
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
    forEach(arg0) {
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
          tmp13 = arg0(tmp10, tmp3, this);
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

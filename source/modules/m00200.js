module.exports = function f202(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp5;
  const _Object = Object;
  const obj = { enumerable: true, get() { /* body not rendered: F2801 */ } };
  Object.defineProperty(exports, "URLSearchParams", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F2802 */ } };
  Object.defineProperty(exports, "URL", obj1);
  const _module = require(177);
  if (!_module) {
    const obj4 = { default: null };
    obj4.default = _module;
    tmp5 = obj4;
  } else {
    tmp5 = _module;
  }
  closure_0 = require(201);
  closure_1 = null;
  if (tmp5.default) {
    const _default = tmp5.default;
    if (typeof _default.getConstants().BLOB_URI_SCHEME === "string") {
      const _default2 = tmp5.default;
      const constants = _default2.getConstants();
      closure_1 = `${tmp6.BLOB_URI_SCHEME}:`;
      if (typeof constants.BLOB_URI_HOST === "string") {
        const _HermesInternal = HermesInternal;
        closure_1 = `${tmp6.BLOB_URI_SCHEME}:` + "//" + constants.BLOB_URI_HOST + "/";
      }
    }
  }
  class URL {
    constructor(global, require) {
      merged = Object.assign({ _searchParamsInstance: null });
      tmp2 = require;
      if (tmp2) {
        obj = /^(?:(?:(?:https?|ftp):)?\/\/)(?:(?:[1-9]\d?|1\d\d|2[01]\d|22[0-3])(?:\.(?:1?\d{1,2}|2[0-4]\d|25[0-5])){2}(?:\.(?:[1-9]\d?|1\d\d|2[0-4]\d|25[0-4]))|(?:(?:[a-z0-9\u00a1-\uffff][a-z0-9\u00a1-\uffff_-]{0,62})?[a-z0-9\u00a1-\uffff]\.)*(?:[a-z\u00a1-\uffff]{2,}\.?))(?::\d{2,5})?(?:[/?#]\S*)?$/;
        if (!obj.test(global)) {
          if (typeof require === "string") {
            obj2 = /^(?:(?:(?:https?|ftp):)?\/\/)(?:(?:[1-9]\d?|1\d\d|2[01]\d|22[0-3])(?:\.(?:1?\d{1,2}|2[0-4]\d|25[0-5])){2}(?:\.(?:[1-9]\d?|1\d\d|2[0-4]\d|25[0-4]))|(?:(?:[a-z0-9\u00a1-\uffff][a-z0-9\u00a1-\uffff_-]{0,62})?[a-z0-9\u00a1-\uffff]\.)*(?:[a-z\u00a1-\uffff]{2,}\.?))(?::\d{2,5})?(?:[/?#]\S*)?$/;
            str1 = require;
            if (!obj2.test(require)) {
              tmp3 = globalThis;
              _TypeError = TypeError;
              _HermesInternal = HermesInternal;
              str = "Invalid base URL: ";
              self = this;
              self2 = this;
              typeError = new TypeError("Invalid base URL: " + require);
              tmp5 = typeError;
              throw typeError;
            }
          } else {
            str1 = require.toString();
          }
          str2 = "/";
          substr = str1;
          if (str1.endsWith("/")) {
            num = 1;
            num2 = 0;
            substr = str1.slice(0, str1.length - 1);
          }
          combined = global;
          if (!global.startsWith("/")) {
            tmp7 = globalThis;
            _HermesInternal2 = HermesInternal;
            combined = "/" + global;
          }
          str3 = combined;
          if (substr.endsWith(combined)) {
            str3 = "";
          }
          tmp8 = globalThis;
          _HermesInternal3 = HermesInternal;
          str4 = "";
          merged._url = "" + substr + str3;
        }
        return merged;
      }
      merged._url = global;
      _url = merged._url;
      if (_url.includes("#")) {
        str5 = merged._url;
        parts = str5.split("#");
        str6 = parts[0];
        str7 = "://";
        obj5 = str6.split("://")[1];
        str8 = "/";
        if (!obj5.includes("/")) {
          str9 = "/#";
          merged._url = parts.join("/#");
        }
      }
      _url2 = merged._url;
      if (!_url2.endsWith("/")) {
        _url3 = merged._url;
        str10 = "?";
        if (!_url3.includes("?")) {
          _url4 = merged._url;
          if (!_url4.includes("#")) {
            str11 = merged._url;
            str12 = "://";
            obj6 = str11.split("://")[1];
            if (obj6) {
              if (!obj6.includes("/")) {
                merged._url = `${tmp._url}/`;
              }
            }
          }
        }
      }
      return;
    }
    static createObjectURL(global) {
      tmp = closure_1_1;
      if (closure_1_1 >= null) {
        tmp5 = globalThis;
        _Error = Error;
        self = this;
        str4 = "Cannot create URL for blob!";
        self2 = this;
        error = new Error("Cannot create URL for blob!");
        tmp7 = error;
        throw error;
      } else {
        tmp2 = global;
        tmp3 = globalThis;
        _HermesInternal = HermesInternal;
        str = "&size=";
        str2 = "?offset=";
        str3 = "";
        tmp4 = tmp;
        return "" + tmp + global.data.blobId + "?offset=" + global.data.offset + "&size=" + global.size;
      }
    }
    static revokeObjectURL(global) {
      return;
    }
    toJSON() {
      return this.toString();
    }
    toString() {
      self = this;
      if (this._searchParamsInstance >= null) {
        return self._url;
      } else {
        str = self._url;
        str2 = "?";
        str3 = str.split("?")[0];
        str4 = "#";
        first = str3.split("#")[0];
        ({ hash, _searchParamsInstance } = self);
        str1 = _searchParamsInstance.toString();
        if (str1) {
          return first + "?" + str1 + hash;
        } else {
          return first + hash;
        }
      }
    }
  }
  const prototype = URL.prototype;
  Object.defineProperty(prototype, "hash", { get: function hash() { /* body not rendered: F2806 */ }, set: undefined });
  Object.defineProperty(prototype, "host", { get: function host() { /* body not rendered: F2807 */ }, set: undefined });
  Object.defineProperty(prototype, "hostname", { get: function hostname() { /* body not rendered: F2808 */ }, set: undefined });
  Object.defineProperty(prototype, "href", { get: function href() { /* body not rendered: F2809 */ }, set: undefined });
  Object.defineProperty(prototype, "origin", { get: function origin() { /* body not rendered: F2810 */ }, set: undefined });
  Object.defineProperty(prototype, "password", { get: function password() { /* body not rendered: F2811 */ }, set: undefined });
  Object.defineProperty(prototype, "pathname", { get: function pathname() { /* body not rendered: F2812 */ }, set: undefined });
  Object.defineProperty(prototype, "port", { get: function port() { /* body not rendered: F2813 */ }, set: undefined });
  Object.defineProperty(prototype, "protocol", { get: function protocol() { /* body not rendered: F2814 */ }, set: undefined });
  Object.defineProperty(prototype, "search", { get: function search() { /* body not rendered: F2815 */ }, set: undefined });
  Object.defineProperty(prototype, "search", { get: undefined, set: function search() { /* body not rendered: F2816 */ } });
  Object.defineProperty(prototype, "searchParams", { get: function searchParams() { /* body not rendered: F2817 */ }, set: undefined });
  Object.defineProperty(prototype, "username", { get: function username() { /* body not rendered: F2820 */ }, set: undefined });
  closure_2 = URL;
}

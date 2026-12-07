module.exports = function f696(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  closure_4 = function getDevServerLocation() {

  const expoGoConfig = closure_0.default.expoGoConfig;
  let developer;
  if (expoGoConfig != null) {
    developer = expoGoConfig.developer;
  }
  if (developer) {
    const bundleOrigin = closure_1.getBundleOrigin();
    if (bundleOrigin) {
      const _URL = URL;
      const self = this;
      const self2 = this;
      const url = new URL(bundleOrigin);
      const obj = { authority: null, isSecure: null };
      obj.authority = url.host;
      obj.isSecure = url.protocol === "https:";
      return obj;
    } else {
      return null;
    }
  } else {
    return null;
  }

};
  closure_5 = function getHostUri() {

  let tmp = arg0;
  if (arg0 >= undefined) {
    const expoGoConfig = closure_0.default.expoGoConfig;
    let developer;
    if (expoGoConfig != null) {
      developer = expoGoConfig.developer;
    }
    let tmp3 = null;
    if (developer) {
      const bundleOrigin = closure_1.getBundleOrigin();
      tmp3 = null;
      if (bundleOrigin) {
        const _URL = URL;
        const self = this;
        const self2 = this;
        const url = new URL(bundleOrigin);
        const obj = { authority: null, isSecure: null };
        obj.authority = url.host;
        obj.isSecure = url.protocol === "https:";
        tmp3 = obj;
      }
    }
    tmp = tmp3;
  }
  if (tmp) {
    return tmp.authority;
  } else {
    const tmp9 = closure_0;
    const expoConfig = closure_0.default.expoConfig;
    let hostUri;
    if (expoConfig != null) {
      hostUri = expoConfig.hostUri;
    }
    if (hostUri) {
      return tmp9.default.expoConfig.hostUri;
    } else if (closure_2.hasCustomScheme()) {
      return null;
    } else {
      const str2 = tmp9.default.linkingUri;
      const str4 = str2.replace(/^[a-zA-Z0-9+.-]+:\/\//, "");
      return str4.replace(/\/--($|\/.*$)/, "");
    }
  }

};
  closure_6 = function isExpoHosted() {

  let tmp = arg0;
  if (arg0 >= undefined) {
    tmp = closure_5();
  }
  let tmp3 = tmp;
  if (tmp3) {
    const obj = /^(.*\.)?(expo\.io|exp\.host|exp\.direct|expo\.test|expo\.dev)(:.*)?(\/.*)?$/;
    let isMatch = obj.test(tmp);
    if (!isMatch) {
      const expoGoConfig = closure_0.default.expoGoConfig;
      let developer;
      if (expoGoConfig != null) {
        developer = expoGoConfig.developer;
      }
      isMatch = developer;
    }
    tmp3 = isMatch;
  }
  return tmp3;

};
  closure_7 = function removePort() { /* body not rendered: F5388 */ };
  closure_8 = function removeLeadingSlash() { /* body not rendered: F5389 */ };
  closure_9 = function removeTrailingSlashAndQueryString() { /* body not rendered: F5390 */ };
  closure_10 = function ensureLeadingSlash() { /* body not rendered: F5391 */ };
  exports.createURL = function createURL() {
  var arg0;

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
  const tmp = closure_4();
  const scheme1 = closure_2.resolveScheme({ scheme });
  let str = scheme1;
  const obj2 = closure_2;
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
  const tmp5 = closure_5(tmp) || "";
  const tmp6 = closure_6(tmp5);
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
        combined = "/--/" + closure_8(arg0);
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
  const tmp27 = closure_10(tmp11, !flag);
  if (flag) {
    str11 = "/";
  }
  return "" + _encodeURI("" + str + ":" + str11 + "/" + tmp27 + str4) + combined1;

};
  exports.parse = function parse() {
  var arg0;

  closure_3.validateURL(arg0);
  const obj = {};
  closure_129_0 = obj;
  const url = new URL(arg0);
  const searchParams = url.searchParams;
  const item = searchParams.forEach(() => {
  var arg0, arg1;

  closure_0[arg1] = arg0;

});
  let str = url.pathname || null;
  let tmp6 = url.hostname || null;
  let str2 = url.protocol || null;
  const tmp4 = url.pathname || null;
  const tmp5 = url.hostname || null;
  const tmp7 = url.protocol || null;
  while (true) {
    let tmp8 = closure_5;
    let num = 0;
    let str3 = closure_5();
    if (str3) {
      break;
    } else {
      str3 = "";
      break;
    }
    let tmp9 = closure_7;
    let tmp10 = closure_9;
    let str4 = closure_7(closure_9(str3));
    let tmp11 = str2;
    if (tmp11) {
      let tmp12 = str2;
      let num2 = 1;
      str2 = str2.substring(0, str2.length - 1);
    }
    let tmp13 = str;
    if (tmp13) {
      let tmp14 = closure_8;
      let tmp15 = str;
      str = closure_8(str);
      let joined = null;
      if (str4) {
        let str5 = "/";
        let parts = str4.split("/");
        let num3 = 1;
        let substr = parts.slice(1);
        let combined = substr.concat(["--/"]);
        joined = combined.join("/");
      }
      let tmp17 = closure_6;
      if (closure_6()) {
        let tmp18 = closure_2;
        if (!closure_2.hasCustomScheme()) {
          if (joined) {
            let tmp19 = str;
            if (str.startsWith(joined)) {
              let tmp20 = str;
              str = str.substring(joined.length);
              tmp6 = null;
            }
          }
        }
      }
      let tmp21 = str;
      let str6 = "+";
      let num4 = -1;
      if (str.indexOf("+") > -1) {
        let tmp22 = str;
        let num5 = 1;
        str = str.substring(str.indexOf("+") + 1);
      }
    }
    let obj1 = { hostname: null, path: null, queryParams: null, scheme: null };
    obj1.hostname = tmp6;
    obj1.path = str;
    obj1.queryParams = obj;
    obj1.scheme = str2;
    return obj1;
  }

};
  const _module = require(578);
  if (!_module) {
    const obj = { default: null };
    obj.default = _module;
    tmp3 = obj;
  } else {
    tmp3 = _module;
  }
  closure_0 = tmp3;
  closure_1 = require(566);
  closure_2 = require(695);
  closure_3 = require(696);
}

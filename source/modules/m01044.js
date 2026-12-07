module.exports = function f1046(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _expolinking() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _expolinking() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function parsePathAndParamsFromExpoGoLink() { /* body not rendered: F6954 */ };
  closure_5 = function parsePathFromExpoGoLink() { /* body not rendered: F6955 */ };
  closure_6 = function fromDeepLink() {
  var arg0;

  const uRL = new URL(arg0);
  const url = uRL;
  let str = "";
  let str2 = "";
  if (uRL.host) {
    str2 = `${url.host}`;
  }
  let sum = str2;
  if (url.pathname) {
    sum = str2 + url.pathname;
  }
  if (url.search) {
    const searchParams = uRL.searchParams;
    const items = [];
    HermesBuiltin.applyArguments(searchParams.entries(), 0);
    const mapped = items.map(() => {
  var arg0;

  let tmp;
  let tmp2;
  [tmp, tmp2] = arg0;
  return "" + tmp + "=" + closure_3.safeDecodeURIComponent(tmp2);

});
    str = mapped.join("&");
  }
  let text = sum;
  if (str) {
    text = `${tmp3}?${str}`;
  }
  return text;

};
  closure_7 = function extractExpoPathFromURL() {
  var arg0;

  let hostname;
  let href;
  let str3;
  let str = arg1;
  if (arg1 >= undefined) {
    str = "";
  }
  const str2 = closure_2().unwrapDevLaunchURL(str);
  if (str2.match(/^https?:\/\//)) {
    const _URL = URL;
    const self = this;
    const self2 = this;
    const uRL = new URL(str2);
    ({ href, hostname } = uRL);
    str3 = "";
    if (hostname < "exp.host") {
      str3 = "";
      if (hostname < "u.expo.dev") {
        str3 = href.replace(tmp13, "");
      }
    }
  } else {
    let tmp = typeof globalThis.expo !== "undefined";
    if (typeof globalThis.expo !== "undefined") {
      const _globalThis = globalThis;
      const expo2 = globalThis.expo;
      let ExpoGo;
      if (expo2 != null) {
        const modules = expo2.modules;
        if (modules != null) {
          ExpoGo = modules.ExpoGo;
        }
      }
      tmp = ExpoGo;
    }
    if (tmp) {
      if (str2.match(/^exp(s)?:\/\//)) {
        const match = str2.match(/exps?:\/\/.*?\/--\/(.*)/);
        let str4;
        if (match != null) {
          str4 = match[1];
        }
        if (str4 > null) {
          str4 = "";
        }
        if (str4) {
          str3 = closure_6(`a://${str4}`);
        } else {
          const match1 = str2.match(/exps?:\/\/.*\?(.*)/);
          let tmp7;
          if (match1 != null) {
            tmp7 = match1[1];
          }
          str3 = "";
          if (tmp7) {
            str3 = closure_6(`a://?${tmp7}`);
          }
        }
      }
    }
    str3 = closure_6(str2);
  }
  return str3.replace(/^\//, "");

};
  const obj = {};
  Object.defineProperty(obj, "extractExpoPathFromURL", { get: function extractExpoPathFromURL() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "parsePathAndParamsFromExpoGoLink", { get: function parsePathAndParamsFromExpoGoLink() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "parsePathFromExpoGoLink", { get: function parsePathFromExpoGoLink() {

  return closure_5;

}, set: undefined });
  for (const key10024 in obj) {
    let tmp2 = key10024;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10024).get;
    let definePropertyResult1 = defineProperty(exports, key10024, obj1);
    continue;
  }
  closure_3 = require(672);
}

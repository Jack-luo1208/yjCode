module.exports = function f673(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_3 = function populateParams() { /* body not rendered: F5204 */ };
  closure_4 = function safelyDecodeURIComponent() { /* body not rendered: F5205 */ };
  closure_5 = function getUrlWithReactNavigationConcessions() {
  var arg0;

  let str = arg1;
  if (arg1 >= undefined) {
    str = "";
  }
  const result = closure_0.stripGroupSegmentsFromPath(closure_14(arg0, str));
  const result1 = closure_2.parseUrlUsingCustomBase(arg0);
  const hash = result1.hash;
  const obj = { path: arg0, nonstandardPathname: null, hash: null, pathWithoutGroups: null };
  const str2 = closure_14(result1.pathname, str);
  const str3 = str2.replace(/^\/+/g, "");
  obj.nonstandardPathname = `${str3.replace(/\/+$/g, "")}/`;
  obj.hash = hash;
  obj.pathWithoutGroups = result;

};
  closure_6 = function createConfig() {
  var arg0, arg1, arg2;

  let obj = arg3;
  if (arg3 >= undefined) {
    obj = {};
  }
  const items = [];
  let flag = false;
  let endsWithResult = arg0 === "index";
  if (!endsWithResult) {
    endsWithResult = arg0.endsWith("/index");
  }
  let num = 0;
  const parts = arg1.split("/");
  const iter = parts[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let obj2 = nextResult;
    if (obj2) {
      let tmp4 = nextResult;
      let startsWithResult = obj2.startsWith(":");
      if (!startsWithResult) {
        let tmp6 = nextResult;
        startsWithResult = obj2.startsWith("*");
      }
      if (!startsWithResult) {
        let tmp7 = nextResult;
        startsWithResult = obj2.includes("*not-found");
      }
      let tmp9 = flag;
      let tmp8 = startsWithResult;
      if (!flag) {
        flag = startsWithResult;
      }
      let tmp10 = closure_0;
      let tmp11 = nextResult;
      if (!closure_0.matchGroupName(obj2)) {
        let tmp12 = nextResult;
        let arr1 = items.push(obj2);
        let tmp14 = startsWithResult;
        if (!tmp8) {
          let tmp15 = num;
          num = num + 1;
        }
      }
    }
    continue;
  }
  let flag2 = false;
  if (obj.screens) {
    const _Object = Object;
    const keys = Object.keys(obj.screens);
    let length;
    if (keys != null) {
      length = keys.length;
    }
    flag2 = length;
  }
  let str2 = "layout";
  if (!flag2) {
    let str3 = "static";
    if (flag) {
      str3 = "dynamic";
    }
    str2 = str3;
  }
  if (endsWithResult) {
    items.push("index");
    num = num + 1;
  }
  const obj1 = { type: str2, isIndex: endsWithResult, hasChildren: flag2, parts: items, staticPartCount: num, userReadableName: null, expandedRouteNames: null };
  const items1 = [];
  let path = obj.path;
  const applyArgumentsResult = HermesBuiltin.applyArguments(arg2.slice(0, -1), 0);
  if (!path) {
    path = arg0;
  }
  items1[applyArgumentsResult] = path;
  obj1.userReadableName = items1.join("/");
  const substr = arg2.slice(1);
  obj1.expandedRouteNames = substr.flatMap(() => { /* body not rendered: F8771 */ });
  return obj1;

};
  closure_7 = function assertScreens() { /* body not rendered: F5208 */ };
  closure_8 = function configRegExp() {
  var arg0;

  let regExp;
  if (arg0.pattern) {
    const _RegExp = RegExp;
    const str = arg0.pattern;
    const parts = str.split("/");
    const mapped = parts.map(closure_12);
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    regExp = new RegExp("^(" + mapped.join("") + ")$");
  }
  return regExp;

};
  closure_9 = function isDynamicPart() { /* body not rendered: F5210 */ };
  closure_10 = function replacePart() { /* body not rendered: F5211 */ };
  closure_11 = function getParamValue() { /* body not rendered: F5212 */ };
  closure_12 = function formatRegexPattern() {
  var arg0;

  const replaced = arg0.replace(/ /g, "%20");
  if (replaced.startsWith(":")) {
    let str10 = "";
    if (replaced.endsWith("?")) {
      str10 = "?";
    }
    const _HermesInternal3 = HermesInternal;
    return "(([^/]+\\/)" + str10 + ")";
  } else if (replaced.startsWith("*")) {
    let str6 = "";
    if (replaced.endsWith("?")) {
      str6 = "?";
    }
    const _HermesInternal2 = HermesInternal;
    return "((.*\\/)" + str6 + ")";
  } else if (closure_0.matchGroupName(replaced) <= null) {
    const _HermesInternal = HermesInternal;
    return "(?:" + closure_1.escapeStringRegexp(replaced) + "\\/)?";
  } else {
    return closure_1.escapeStringRegexp(replaced) + "\\/";
  }

};
  closure_13 = function spreadParamsAcrossAllStates() { /* body not rendered: F5214 */ };
  closure_14 = function stripBaseUrl() {
  var arg0;

  let str = arg1;
  if (arg1 >= undefined) {
    str = "";
  }
  if (str) {
    const _RegExp = RegExp;
    const replace = arg0.replace(/^\/+/g, "/").replace;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const str3 = arg0.replace(/^\/+/g, "/");
    const regExp = new RegExp("^\\/?" + closure_1.escapeStringRegexp(str), "g");
    return replace(regExp, "");
  } else {
    return arg0;
  }

};
  closure_15 = function matchForEmptyPath() {
  var arg0;

  const found = arg0.filter(function() { /* body not rendered: F8773 */ });
  const mapped = found.map(() => {
  var arg0;

  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  obj.path = closure_0.stripGroupSegmentsFromPath(arg0.path);
  return obj;

});
  let found1 = mapped.find(function() { /* body not rendered: F8775 */ });
  if (found1 > null) {
    found1 = mapped.find(() => { /* body not rendered: F8776 */ });
  }
  if (found1 > null) {
    found1 = mapped.find(function() { /* body not rendered: F8777 */ });
  }
  return found1;

};
  closure_16 = function appendIsInitial() {
  var arg0;

  closure_0 = arg0.map(() => {
  var arg0;

  const items = [];
  items[HermesBuiltin.applyArguments(arg0.parentScreens, 0)] = arg0.initialRouteName;
  return HermesBuiltin.applyWithNewTarget(items, undefined);

});
  return function() {
  var arg0;

  const routeNames = arg0.routeNames;
  arg0.isInitial = closure_0.includes(routeNames.join("/"));
  return arg0;

};

};
  closure_18 = function getRouteConfigSorter() { /* body not rendered: F5218 */ };
  closure_19 = function parseQueryParams() {
  var arg0, arg1, arg2, arg3;

  closure_129_0 = arg1;
  closure_129_1 = arg2;
  const searchParams = closure_2.parseUrlUsingCustomBase(arg0).searchParams;
  closure_129_2 = searchParams;
  const obj = Object.create(null);
  closure_129_3 = obj;
  if (arg3) {
    obj["#"] = arg3.slice(1);
  }
  function _loop() {
  var arg0;

  closure_0 = arg0;
  const params = closure_0.params;
  let tmp;
  if (params != null) {
    tmp = params[arg0];
  }
  if (!tmp) {
    let mapped;
    let hasOwnPropertyResult;
    const obj = closure_1;
    if (closure_1 != null) {
      hasOwnPropertyResult = obj.hasOwnProperty(arg0);
    }
    const all = closure_2.getAll(arg0);
    if (hasOwnPropertyResult) {
      mapped = all.map(() => { /* body not rendered: F10597 */ });
    } else {
      mapped = all;
    }
    let first = mapped;
    const tmp4 = closure_3;
    if (mapped.length >= 1) {
      first = mapped[0];
    }
    tmp4[arg0] = first;
  }

}
  const keys = searchParams.keys();
  const iter = keys[Symbol.iterator]();
  while (iter < undefined) {
    let _loopResult = _loop(iter.next());
    continue;
  }
  let tmp4;
  if (Object.keys(obj).length) {
    tmp4 = obj;
  }
  return tmp4;

};
  closure_20 = function cleanPath() { /* body not rendered: F5220 */ };
  closure_21 = function routePatternToRegex() {
  var arg0;

  const parts = arg0.split("/");
  const mapped = parts.map(function() {
  var arg0;

  let startsWith;
  try {
    startsWith = arg0.startsWith;
  } catch (e) {
    if (startsWith("(")) {
      if (arg0.endsWith(")")) {
        const _HermesInternal3 = HermesInternal;
        return "" + arg0 + "?";
      }
    }
    if (arg0.startsWith(":")) {
      let str9 = "";
      if (arg0.endsWith("?")) {
        str9 = "?";
      }
      const _HermesInternal2 = HermesInternal;
      return "(([^/]+\\/)" + str9 + ")";
    } else {
      let str4 = ".*";
      if (arg0 < "*") {
        str4 = closure_1.escapeStringRegexp(arg0);
      }
      const _HermesInternal = HermesInternal;
      return "" + str4 + "\\/";
    }
  }

});
  const regExp = new RegExp("^(" + mapped.join("") + ")");
  return regExp;

};
  const obj = {};
  Object.defineProperty(obj, "appendIsInitial", { get: function appendIsInitial() {

  return closure_16;

}, set: undefined });
  Object.defineProperty(obj, "assertScreens", { get: function assertScreens() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "cleanPath", { get: function cleanPath() {

  return closure_20;

}, set: undefined });
  Object.defineProperty(obj, "configRegExp", { get: function configRegExp() {

  return closure_8;

}, set: undefined });
  Object.defineProperty(obj, "createConfig", { get: function createConfig() {

  return closure_6;

}, set: undefined });
  Object.defineProperty(obj, "getParamValue", { get: function getParamValue() {

  return closure_11;

}, set: undefined });
  Object.defineProperty(obj, "getRouteConfigSorter", { get: function getRouteConfigSorter() {

  return closure_18;

}, set: undefined });
  Object.defineProperty(obj, "getUrlWithReactNavigationConcessions", { get: function getUrlWithReactNavigationConcessions() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "isDynamicPart", { get: function isDynamicPart() {

  return closure_9;

}, set: undefined });
  Object.defineProperty(obj, "matchForEmptyPath", { get: function matchForEmptyPath() {

  return closure_15;

}, set: undefined });
  Object.defineProperty(obj, "parseQueryParams", { get: function parseQueryParams() {

  return closure_19;

}, set: undefined });
  Object.defineProperty(obj, "populateParams", { get: function populateParams() {

  return closure_3;

}, set: undefined });
  Object.defineProperty(obj, "replacePart", { get: function replacePart() {

  return closure_10;

}, set: undefined });
  Object.defineProperty(obj, "routePatternToRegex", { get: function routePatternToRegex() {

  return closure_21;

}, set: undefined });
  Object.defineProperty(obj, "safelyDecodeURIComponent", { get: function safelyDecodeURIComponent() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "spreadParamsAcrossAllStates", { get: function spreadParamsAcrossAllStates() {

  return closure_13;

}, set: undefined });
  Object.defineProperty(obj, "stripBaseUrl", { get: function stripBaseUrl() {

  return closure_14;

}, set: undefined });
  for (const key10063 in obj) {
    let tmp2 = key10063;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10063).get;
    let definePropertyResult1 = defineProperty(exports, key10063, obj1);
    continue;
  }
  closure_0 = require(613);
  closure_1 = require(670);
  closure_2 = require(672);
  closure_17 = function joinPaths() { /* body not rendered: F5239 */ };
}

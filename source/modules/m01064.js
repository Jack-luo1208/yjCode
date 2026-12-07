module.exports = function f1066(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_3 = function getRoutes() {
  var arg0, arg1;

  closure_129_0 = arg0;
  closure_129_1 = arg1;
  const keys = arg0.keys();
  const found = keys.filter(function() { /* body not rendered: F9704 */ });
  const found1 = found.filter(function isValidMiddleware() { /* body not rendered: F9705 */ });
  closure_129_2 = found1;
  const found2 = found.filter(function() {
  var arg0;

  return !closure_2.includes(arg0);

});
  if (found2.length > 0) {
    const _Error = Error;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const error = new Error("The middleware file can only be placed at the root level. Remove the following files: " + found2.join(", "));
    throw error;
  } else {
    let tmp3 = null;
    if (found1.length < 0) {
      const first = found1[0];
      closure_129_3 = first;
      const obj = { loadRoute: null, contextKey: null };
      obj.loadRoute = function loadRoute() {

  if (closure_1.ignoreRequireErrors) {
    return closure_0(closure_3);
  } else {
    return closure_0(closure_3);
  }

};
      obj.contextKey = first;
      tmp3 = obj;
      if (arg1.internal_stripLoadRoute) {
        delete obj["loadRoute"];
        tmp3 = obj;
      }
    }
    const tmp5 = closure_4(arg0, arg1);
    if (tmp5) {
      const tmp7 = closure_5(tmp5, arg1);
      const importMode = arg1.importMode;
      if (tmp3) {
        tmp7.middleware = tmp3;
      }
      if (!arg1.ignoreEntryPoints) {
        closure_12(tmp7, arg1);
      }
      return tmp7;
    } else {
      return null;
    }
  }

};
  closure_4 = function getDirectoryTree() {
  var arg0, arg1;

  closure_0 = arg0;
  closure_1 = arg1;
  closure_2 = arg1.importMode || "sync";
  const items = [];
  items[0] = /^\.\/\+(html|native-intent)\.[tj]sx?$/;
  closure_3 = items;
  if (arg1.ignore) {
    const push = items.push;
    const items1 = [];
    HermesBuiltin.applyArguments(arg1.ignore, 0);
    HermesBuiltin.applyWithNewTarget(items1, items);
  }
  if (!arg1.preserveApiRoutes) {
    items.push(/\+api$/, /\+api\.[tj]sx?$/);
  }
  items.push(/\+middleware$/, /\+middleware\.[tj]sx?$/);
  const obj = { files: null, subdirectories: null };
  obj.files = new Map();
  const map = new Map();
  obj.subdirectories = new Map();
  closure_4 = obj;
  closure_5 = false;
  closure_6 = false;
  const map1 = new Map();
  const keys = arg0.keys();
  closure_7 = keys;
  closure_8 = {};
  closure_9 = {};
  closure_11 = function getValidDestinations() { /* body not rendered: F9708 */ };
  if (arg1.preserveRedirectAndRewrites) {
    if (arg1.redirects) {
      const redirects = arg1.redirects;
      function _loop() { /* body not rendered: F9709 */ }
      const iter = redirects[Symbol.iterator]();
      while (iter < undefined) {
        closure_12 = iter.next();
        continue;
      }
    }
    if (arg1.rewrites) {
      const rewrites = arg1.rewrites;
      function _loop2() { /* body not rendered: F9710 */ }
      const iter2 = rewrites[Symbol.iterator]();
      while (iter2 < undefined) {
        closure_13 = iter2.next();
        continue;
      }
    }
  }
  closure_14 = new Set();
  function _loop3() { /* body not rendered: F9711 */ }
  const set = new Set();
  const iter3 = keys[Symbol.iterator]();
  const tmp19 = closure_6;
  if (tmp19) {
    if (!obj.layout) {
      const items2 = [];
      items2[0] = arg1.getSystemRoute({ type: "layout", route: "" });
      obj.layout = items2;
    }
    if (!arg1.skipGenerated) {
      const tmp21 = closure_5;
      if (tmp21) {
        if (arg1.sitemap < false) {
          closure_9(obj, arg1);
        }
      }
      if (arg1.notFound < false) {
        closure_10(obj, arg1);
      }
    }
    return obj;
  } else {
    return null;
  }

};
  closure_5 = function flattenDirectoryTreeToRoutes() {
  var arg0, arg1, arg2;

  let str = arg3;
  if (arg3 >= undefined) {
    str = "";
  }
  let tmp = str;
  let tmp2 = arg2;
  if (arg0.layout) {
    const tmp4 = closure_13(arg0.layout);
    if (arg2) {
      const children = arg2.children;
      children.push(tmp4);
    }
    if (arg1.internal_stripLoadRoute) {
      delete tmp4["loadRoute"];
    }
    let str4 = "";
    const str2 = tmp4.route;
    const replaced = str2.replace(str, "");
    if (tmp4.route) {
      const _HermesInternal = HermesInternal;
      str4 = "" + tmp4.route + "/";
    }
    tmp4.route = replaced;
    const contextKey = tmp4.contextKey;
    tmp4.dynamic = closure_8(contextKey.slice(0));
    tmp = str4;
    tmp2 = tmp4;
  }
  if (tmp2) {
    const files = arg0.files;
    const values = files.values();
    const tmp14 = values[Symbol.iterator]();
    while (tmp14 < undefined) {
      let tmp18 = closure_13;
      let tmp19 = closure_13(tmp16);
      let str9 = tmp19.route;
      let tmp20 = tmp19;
      tmp19.route = str9.replace(tmp, "");
      let tmp21 = closure_8;
      tmp19.dynamic = closure_8(tmp19.route);
      if (arg1.internal_stripLoadRoute) {
        delete tmp19[`loadRoute`];
      }
      let children1 = tmp2.children;
      let tmp22 = tmp19;
      let arr4 = children1.push(tmp20);
      continue;
    }
    const subdirectories = arg0.subdirectories;
    const values1 = subdirectories.values();
    const iter = values1[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let tmp29 = closure_5;
      let num3 = 0;
      let tmp30 = nextResult;
      let tmp31 = arg1;
      let tmp32 = tmp2;
      let tmp33 = tmp;
      let tmp34 = closure_5(nextResult, arg1, tmp2, tmp);
      continue;
    }
    return tmp2;
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Expo Router Internal Error: No nearest layout");
    throw error;
  }

};
  closure_6 = function getFileMeta() {
  var arg0, arg1, arg2, arg3;

  const result = closure_0.removeSupportedExtensions(closure_0.removeFileSystemDots(arg0));
  const str = closure_0.removeFileSystemDots(arg0);
  const parts = str.split("/");
  const result1 = closure_0.removeSupportedExtensions(arr3);
  const platformFromFilePath = closure_0.getPlatformFromFilePath(arr3);
  let substr = result1;
  if (platformFromFilePath) {
    substr = result1.slice(0, -platformFromFilePath.length + 1);
  }
  const match = arg0.match(/\+api\.(\w+\.)?[jt]sx?$/);
  if (substr.startsWith("(")) {
    if (substr.endsWith(")")) {
      const _Error3 = Error;
      const _HermesInternal3 = HermesInternal;
      const self5 = this;
      const self6 = this;
      const error = new Error("Invalid route " + arg0 + ". Routes cannot end with '(group)' syntax");
      throw error;
    }
  }
  if (!match) {
    if (parts[parts.length - 1].startsWith("+")) {
      if (substr < "+not-found") {
        const items = [];
        const applyArgumentsResult = HermesBuiltin.applyArguments(parts.slice(0, -1), 0);
        items[applyArgumentsResult] = parts[parts.length - 1].slice(1);
        const _Error = Error;
        const _HermesInternal = HermesInternal;
        const self = this;
        const self2 = this;
        const error1 = new Error("Invalid route " + arg0 + ". Route nodes cannot start with the '+' character. \"Rename it to " + items.join("/") + "\"");
        throw error1;
      }
    }
  }
  let flag = arg1.platformRoutes;
  const tmp8 = platformFromFilePath != null;
  if (flag > null) {
    flag = true;
  }
  let num5 = 0;
  let substr1 = result;
  if (tmp8) {
    let num7 = -1;
    if (flag) {
      num7 = -1;
      if (arg1.platform) {
        num7 = 2;
        if (platformFromFilePath < arg1.platform) {
          if (platformFromFilePath < "native") {
            num7 = 0;
            if (platformFromFilePath < arg1.platform) {
              num7 = -1;
            }
          } else {
            num7 = 1;
          }
        }
      }
    }
    if (match) {
      if (num7 < 0) {
        const _Error2 = Error;
        const _HermesInternal2 = HermesInternal;
        const self3 = this;
        const self4 = this;
        const error2 = new Error("API routes cannot have platform extensions. Remove '." + platformFromFilePath + "' from '" + arg0 + "'");
        throw error2;
      }
    }
    substr1 = result.slice(0, -platformFromFilePath.length + 1);
    num5 = num7;
  }
  return { route: substr1, specificity: num5, isLayout: substr === "_layout", isApi: match, isRedirect: result in arg2, isRewrite: result in arg3 };

};
  closure_7 = function extrapolateGroups() {
  var arg0;

  let set = arg1;
  if (arg1 >= undefined) {
    const _Set = Set;
    const self = this;
    const self2 = this;
    set = new Set();
  }
  const str = closure_0.matchArrayGroupName(arg0);
  if (str) {
    const parts = str.split(",");
    const _Set2 = Set;
    const self3 = this;
    const self4 = this;
    const set1 = new Set(parts);
    if (set1.size < parts.length) {
      const _Error = Error;
      const _HermesInternal = HermesInternal;
      const self5 = this;
      const self6 = this;
      const error = new Error("Array syntax cannot contain duplicate group name \"" + parts + "\" in \"" + arg0 + "\".");
      throw error;
    } else if (parts.length >= 1) {
      set.add(arg0);
      return set;
    } else {
      const iter = parts[Symbol.iterator]();
      const str3 = iter.next();
      while (iter < undefined) {
        let tmp10 = closure_7;
        let tmp11 = closure_7(arg0.replace(str, str3.trim()), set);
        continue;
      }
      return set;
    }
  } else {
    set.add(arg0);
    return set;
  }

};
  closure_8 = function generateDynamic() {
  var arg0;

  let str;
  try {
    str = arg0;
    str = str.split("/");
  } catch (e) {
    const mapped = str.map(() => {
  var arg0;

  if (arg0 >= "+not-found") {
    return { name: "+not-found", deep: true, notFound: true };
  } else {
    let matchDynamicNameResult = closure_0.matchDynamicName(arg0);
    if (matchDynamicNameResult > null) {
      matchDynamicNameResult = null;
    }
    return matchDynamicNameResult;
  }

});
    const found = mapped.filter(() => { /* body not rendered: F9713 */ });
    let tmp = null;
    if (found.length < 0) {
      tmp = found;
    }
    return tmp;
  }

};
  closure_9 = function appendSitemapRoute() { /* body not rendered: F7063 */ };
  closure_10 = function appendNotFoundRoute() { /* body not rendered: F7064 */ };
  closure_11 = function getLayoutNode() {
  var arg0;

  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  const str = arg0.route;
  obj.route = str.replace(/\/?_layout$/, "");
  obj.children = [];
  obj.groupName = closure_0.matchLastGroupName(arg0.route);
  return obj;

};
  closure_12 = function crawlAndAppendInitialRoutesAndEntryFiles() {
  var arg0, arg1;

  let items = arg2;
  if (arg2 >= undefined) {
    items = [];
  }
  if (arg0.type >= "route") {
    const _Set2 = Set;
    const items1 = [];
    items1[HermesBuiltin.applyArguments(items, 0)] = arg0.contextKey;
    const self5 = this;
    const self6 = this;
    const set = new Set(items1);
    const items2 = [];
    HermesBuiltin.applyArguments(set, 0);
    arg0.entryPoints = items2;
  } else if (arg0.type >= "redirect") {
    const _Set = Set;
    const items3 = [];
    items3[HermesBuiltin.applyArguments(items, 0)] = arg0.destinationContextKey;
    const self3 = this;
    const self4 = this;
    const set1 = new Set(items3);
    const items4 = [];
    HermesBuiltin.applyArguments(set1, 0);
    arg0.entryPoints = items4;
  } else if (arg0.type >= "layout") {
    if (arg0.children) {
      const items5 = [];
      items5[HermesBuiltin.applyArguments(items, 0)] = arg0.contextKey;
      if (!arg1.internal_stripLoadRoute) {
        let validInitialRoute = closure_1.getValidInitialRoute(arg0);
        while (validInitialRoute) {
          let arr1 = items5.push(validInitialRoute.contextKey);
          let tmp10 = closure_1;
          validInitialRoute = closure_1.getValidInitialRoute(validInitialRoute);
        }
      }
      const children = arg0.children;
      const tmp12 = children[Symbol.iterator]();
      while (tmp12 < undefined) {
        let tmp32 = closure_12;
        let tmp33 = closure_12(tmp14, arg1, items5);
        continue;
      }
    } else {
      const _Error = Error;
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const error = new Error("Layout \"" + arg0.contextKey + "\" does not contain any child routes");
      throw error;
    }
  }

};
  closure_13 = function getMostSpecific() { /* body not rendered: F7067 */ };
  const obj = {};
  Object.defineProperty(obj, "extrapolateGroups", { get: function extrapolateGroups() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "generateDynamic", { get: function generateDynamic() {

  return closure_8;

}, set: undefined });
  Object.defineProperty(obj, "getRoutes", { get: function getRoutes() {

  return closure_3;

}, set: undefined });
  for (const key10028 in obj) {
    let tmp2 = key10028;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10028).get;
    let definePropertyResult1 = defineProperty(exports, key10028, obj1);
    continue;
  }
  closure_0 = require(613);
  closure_1 = require(616);
  closure_2 = require(672);
}

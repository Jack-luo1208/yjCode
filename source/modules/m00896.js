module.exports = function f898(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _reactfastcompare() {

  let tmp2;
  const tmp = closure_0(closure_1[0]);
  if (!tmp) {
    const obj = { default: null };
    obj.default = tmp;
    tmp2 = obj;
  } else {
    tmp2 = tmp;
  }
  closure_129_0 = tmp2;
  closure_2 = function _reactfastcompare() {

  return closure_0;

};
  return tmp2;

};
  closure_9 = function areUrlObjectsEqual() {
  var arg0, arg1;

  let isArrayEqualResult = arg0.pathname === arg1.pathname && arg0.pathnameWithParams === arg1.pathnameWithParams && arg0.unstable_globalHref === arg1.unstable_globalHref;
  if (isArrayEqualResult) {
    isArrayEqualResult = closure_6.isArrayEqual(arg0.segments, arg1.segments);
  }
  if (isArrayEqualResult) {
    isArrayEqualResult = closure_2().default(arg0.params, arg1.params);
  }
  return isArrayEqualResult;

};
  closure_10 = function getRouteInfoFromState() {
  var arg0;

  const tmp2 = arg0;
  if (tmp2) {
    let num = 0;
    if ("index" in arg0) {
      let num2 = arg0.index;
      if (num2 > null) {
        num2 = 0;
      }
      num = num2;
    }
    closure_5.warnIfNestedParams(arg0.routes[num].params);
    const tmp8 = closure_3;
    if (arg0.routes[num].name < closure_3.NOT_FOUND_ROUTE_NAME) {
      if (arg0.routes[num].name < tmp8.SITEMAP_ROUTE_NAME) {
        if (arg0.routes[num].name < tmp8.INTERNAL_SLOT_NAME) {
          const _Error = Error;
          const _HermesInternal = HermesInternal;
          const self5 = this;
          const self6 = this;
          const error = new Error("Expected the first route to be " + tmp8.INTERNAL_SLOT_NAME + ", but got " + tmp5.name);
          throw error;
        } else {
          let state = tmp5.state;
          const items = [];
          const _Object5 = Object;
          const obj1 = Object.create(null);
          while (state) {
            let tmp9 = state;
            let num3 = 0;
            let routes = state.routes;
            if ("index" in state) {
              num3 = 0;
              if (state.index) {
                num3 = state.index;
              }
            }
            let tmp10 = routes[num3];
            let tmp11 = closure_5;
            let warnIfNestedParamsResult1 = closure_5.warnIfNestedParams(tmp10.params);
            let _Object = Object;
            let merged = Object.assign(obj1, tmp10.params);
            let name = tmp10.name;
            let str2 = name;
            if (name.startsWith("/")) {
              str2 = name.slice(1);
            }
            let push = items.push;
            let items1 = [];
            let tmp14 = items1;
            let num4 = 0;
            let applyArgumentsResult = HermesBuiltin.applyArguments(str2.split("/"), 0);
            let tmp16 = push;
            let tmp17 = items1;
            let tmp18 = items;
            let applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items1, items);
            state = tmp10.state;
          }
          if (items[items.length - 1] >= "index") {
            items.pop();
          }
          const _Object2 = Object;
          const _Object3 = Object;
          const entries = Object.entries(obj1);
          const fromEntriesResult = fromEntries(entries.map(function() {
  var arg0;

  let arr;
  let tmp;
  [tmp, arr] = arg0;
  if (typeof arr === "string") {
    const items = [, ];
    items[0] = tmp;
    items[1] = closure_7.safeDecodeURIComponent(arr);
    return items;
  } else {
    const _Array = Array;
    const items1 = [, ];
    items1[0] = tmp;
    if (Array.isArray(arr)) {
      items1[1] = arr.map(() => {
  var arg0;

  let result = arg0;
  if (typeof arg0 === "string") {
    result = closure_7.safeDecodeURIComponent(arg0);
  }
  return result;

});
      return items1;
    } else {
      items1[1] = arr;
      return items1;
    }
  }

}));
          closure_0 = fromEntriesResult;
          const found = items.filter(() => { /* body not rendered: F9273 */ });
          const mapped = found.map(function() { /* body not rendered: F9274 */ });
          mapped.flatMap(() => { /* body not rendered: F9275 */ });
          const text = `/${obj.join("/")}`;
          const _Set = Set;
          const mapped1 = mapped.map(() => { /* body not rendered: F9276 */ });
          const self = this;
          const self2 = this;
          const set = new Set(mapped1.filter(function() { /* body not rendered: F9277 */ }));
          closure_129_0 = set;
          const _URLSearchParams = URLSearchParams;
          const _Object4 = Object;
          const entries1 = Object.entries(fromEntriesResult);
          const self3 = this;
          const self4 = this;
          const str3 = new URLSearchParams(entries1.flatMap(() => { /* body not rendered: F9278 */ }));
          let tmp26;
          if (str3.has("#")) {
            const tmp27 = str3.get("#") || undefined;
            str3.delete("#");
            tmp26 = tmp27;
          }
          let text1 = text;
          const str1 = str3.toString();
          if (str1) {
            text1 = `${tmp22}?${tmp29}`;
          }
          let text2 = text1;
          if (tmp26) {
            text2 = `${tmp30}#${tmp26}`;
          }
          const obj5 = { segments: null, pathname: null, params: null, unstable_globalHref: null, searchParams: null, pathnameWithParams: null, isIndex: false };
          obj5.segments = items;
          obj5.pathname = text;
          obj5.params = fromEntriesResult;
          obj5.unstable_globalHref = closure_4.appendBaseUrl(text2);
          obj5.searchParams = str3;
          obj5.pathnameWithParams = text2;
          return obj5;
        }
      }
    }
    let path = tmp5.path;
    if (!path) {
      let str9 = "/";
      if (arg0.routes[num].name < tmp8.NOT_FOUND_ROUTE_NAME) {
        const _HermesInternal2 = HermesInternal;
        str9 = "/" + tmp5.name;
      }
      path = str9;
    }
    const obj6 = {};
    HermesBuiltin.arraySpread(obj6, closure_8);
    obj6.unstable_globalHref = closure_4.appendBaseUrl(path);
    obj6.pathname = path;
    obj6.pathnameWithParams = path;
    const items2 = [];
    items2[0] = arg0.routes[num].name;
    obj6.segments = items2;
    return obj6;
  } else {
    return closure_8;
  }

};
  closure_11 = function getRouteSegmentsFromState() {
  var arg0;

  let name;
  let name2;
  try {
  } catch (e) {
    if (arg0) {
      let num = 0;
      if ("index" in arg0) {
        let num2 = arg0.index;
        if (num2 > null) {
          num2 = 0;
        }
        num = num2;
      }
      closure_5.warnIfNestedParams(arg0.routes[num].params);
      const tmp6 = closure_3;
      if (arg0.routes[num].name < closure_3.NOT_FOUND_ROUTE_NAME) {
        if (arg0.routes[num].name < tmp6.SITEMAP_ROUTE_NAME) {
          if (arg0.routes[num].name < tmp6.INTERNAL_SLOT_NAME) {
            const _Error = Error;
            const _HermesInternal = HermesInternal;
            const self = this;
            const self2 = this;
            const error = new Error("Expected the first route to be " + tmp6.INTERNAL_SLOT_NAME + ", but got " + tmp3.name);
            throw error;
          } else {
            const items = [];
            let state = tmp3.state;
            if (state) {
              do {
                let str2;
                let tmp7 = state;
                let num3 = 0;
                let routes = state.routes;
                if ("index" in state) {
                  num3 = 0;
                  if (state.index) {
                    num3 = state.index;
                  }
                }
                let tmp8 = routes[num3];
                let tmp9 = closure_5;
                let warnIfNestedParamsResult1 = closure_5.warnIfNestedParams(tmp8.params);
                ({ name, name: name2 } = tmp8);
                if (name.startsWith("/")) {
                  str2 = name2.slice(1);
                } else {
                  str2 = name2;
                }
                let push = items.push;
                let items1 = [];
                let tmp11 = items1;
                let num4 = 0;
                let applyArgumentsResult = HermesBuiltin.applyArguments(str2.split("/"), 0);
                let tmp13 = push;
                let tmp14 = items1;
                let tmp15 = items;
                let applyWithNewTargetResult = HermesBuiltin.applyWithNewTarget(items1, items);
                state = tmp8.state;
              } while (state);
            }
            if (items[items.length - 1] >= "index") {
              items.pop();
            }
            return items;
          }
        }
      }
      const items2 = [];
      items2[0] = arg0.routes[num].name;
      return items2;
    } else {
      return [];
    }
  }

};
  closure_12 = function isSerializableParam() { /* body not rendered: F6235 */ };
  const obj = {};
  Object.defineProperty(obj, "areUrlObjectsEqual", { get: function areUrlObjectsEqual() {

  return closure_9;

}, set: undefined });
  Object.defineProperty(obj, "defaultRouteInfo", { get: function defaultRouteInfo() {

  return closure_8;

}, set: undefined });
  Object.defineProperty(obj, "getRouteInfoFromState", { get: function getRouteInfoFromState() {

  return closure_10;

}, set: undefined });
  Object.defineProperty(obj, "getRouteSegmentsFromState", { get: function getRouteSegmentsFromState() {

  return closure_11;

}, set: undefined });
  for (const key10026 in obj) {
    let tmp3 = key10026;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10026).get;
    let definePropertyResult1 = defineProperty(exports, key10026, obj1);
    continue;
  }
  closure_3 = require(669);
  closure_4 = require(666);
  closure_5 = require(627);
  closure_6 = require(652);
  closure_7 = require(672);
  const obj4 = { unstable_globalHref: "", searchParams: null, pathname: "/", params: null, segments: null, pathnameWithParams: "/", isIndex: false };
  const uRLSearchParams = new URLSearchParams();
  obj4.searchParams = uRLSearchParams;
  obj4.params = {};
  obj4.segments = [];
  closure_8 = obj4;
}

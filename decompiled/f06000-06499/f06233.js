function getRouteInfoFromState(arg0) {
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
          const fromEntriesResult = fromEntries(entries.map(function() { /* body not rendered: F9272 */ }));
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
}

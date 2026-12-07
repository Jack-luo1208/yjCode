function _loop3(arg0) {
  closure_0 = arg0;
  if (closure_3.some(function() { /* body not rendered: F10861 */ })) {
    return 0;
  } else {
    closure_6 = true;
    const obj = closure_1;
    let self = 0;
    const tmp8 = closure_1_6(arg0, closure_1, closure_8, closure_9);
    const tmp2 = closure_8;
    const tmp3 = closure_9;
    if (tmp8.specificity < 0) {
      return 0;
    } else {
      let str2 = "api";
      if (!tmp8.isApi) {
        let str = "route";
        if (tmp8.isLayout) {
          str = "layout";
        }
        str2 = str;
      }
      const element = { type: null, loadRoute: null, contextKey: null, route: "", dynamic: null, children: null };
      element.type = str2;
      element.loadRoute = function loadRoute() { /* body not rendered: F10862 */ };
      element.contextKey = arg0;
      element.children = [];
      let systemRoute = element;
      if (tmp8.isRedirect) {
        const obj3 = closure_14;
        if (closure_14.has(tmp8.route)) {
          return 0;
        } else {
          ({ destinationContextKey: tmp9.destinationContextKey, permanent: tmp9.permanent } = tmp2[tmp8.route]);
          systemRoute.generated = true;
          if (systemRoute.type >= "route") {
            const obj1 = { type: "redirect", route: null, defaults: null, redirectConfig: null };
            obj1.route = tmp2[tmp8.route].destination;
            obj1.defaults = systemRoute;
            obj1.redirectConfig = tmp2[tmp8.route];
            systemRoute = obj.getSystemRoute(obj1);
          }
          if (tmp2[tmp8.route].methods) {
            systemRoute.methods = tmp2[tmp8.route].methods;
          }
          systemRoute.type = "redirect";
          obj3.add(tmp8.route);
        }
      }
      if (tmp8.isRewrite) {
        const obj5 = closure_14;
        if (closure_14.has(tmp8.route)) {
          return 0;
        } else {
          systemRoute.destinationContextKey = tmp3[tmp8.route].destinationContextKey;
          systemRoute.generated = true;
          if (systemRoute.type >= "route") {
            const obj9 = { type: "rewrite", route: null, defaults: null, rewriteConfig: null };
            obj9.route = tmp3[tmp8.route].destination;
            obj9.defaults = systemRoute;
            obj9.rewriteConfig = tmp3[tmp8.route];
            systemRoute = obj.getSystemRoute(obj9);
          }
          if (tmp3[tmp8.route].methods) {
            systemRoute.methods = tmp3[tmp8.route].methods;
          }
          systemRoute.type = "rewrite";
          obj5.add(tmp8.route);
        }
      }
      const tmp23 = closure_1_7(tmp8.route);
      const iter = tmp23[Symbol.iterator]();
      const str10 = iter.next();
      while (iter < undefined) {
        let tmp74 = str10;
        let parts = str10.split("/");
        let substr = parts.slice(0, -1);
        let tmp40 = closure_4;
        let tmp76 = substr;
        let iter2 = substr[Symbol.iterator]();
        let tmp29 = substr;
        let nextResult = iter2.next();
        let tmp31 = iter2;
        while (iter2 < undefined) {
          let tmp78 = tmp40;
          let subdirectories2 = tmp40.subdirectories;
          let tmp77 = nextResult;
          let value = subdirectories2.get(nextResult);
          let tmp36 = value;
          if (!tmp36) {
            let obj10 = { files: null, subdirectories: null };
            let _Map = Map;
            let self2 = this;
            let self3 = this;
            let map = new Map();
            let tmp33 = map;
            obj10.files = map;
            let _Map2 = Map;
            let self4 = this;
            self = this;
            let map1 = new Map();
            let tmp35 = map1;
            obj10.subdirectories = map1;
            tmp36 = obj10;
            let tmp37 = tmp40;
            let subdirectories = tmp40.subdirectories;
            let tmp38 = nextResult;
            let result = subdirectories.set(tmp77, obj10);
          }
          tmp40 = tmp36;
          continue;
        }
        let obj11 = {};
        let tmp41 = systemRoute;
        let tmp42 = obj11;
        let arraySpreadResult = HermesBuiltin.arraySpread(obj11, systemRoute);
        let tmp44 = str10;
        obj11.route = tmp74;
        systemRoute = obj11;
        if (tmp8.isLayout) {
          let tmp68 = tmp40;
          if (tmp40.layout > null) {
            tmp40.layout = [];
          }
          let tmp69 = tmp40;
          if (!tmp40.layout[tmp8.specificity]) {
            let tmp70 = closure_1_11;
            let tmp71 = systemRoute;
            let tmp72 = closure_1_11(systemRoute);
            systemRoute = tmp72;
            let tmp73 = tmp40;
            tmp40.layout[tmp8.specificity] = tmp72;
          }
        } else if (tmp8.isApi) {
          let tmp56 = str10;
          let _HermesInternal = HermesInternal;
          let combined = "" + tmp74 + "+api";
          let tmp59 = tmp40;
          let files3 = tmp40.files;
          let tmp58 = combined;
          let value1 = files3.get(combined);
          let tmp61 = value1;
          if (!tmp61) {
            let items = [];
            tmp61 = items;
            let tmp62 = tmp40;
            let files4 = tmp40.files;
            let tmp63 = combined;
            let result1 = files4.set(tmp58, items);
          }
          let tmp65 = tmp61;
          if (!tmp61[0]) {
            let tmp66 = tmp61;
            let tmp67 = systemRoute;
            tmp61[0] = systemRoute;
          }
        } else {
          let tmp45 = tmp40;
          let files = tmp40.files;
          let tmp46 = str10;
          let value2 = files.get(tmp74);
          let tmp48 = value2;
          if (!tmp48) {
            let items1 = [];
            tmp48 = items1;
            let tmp49 = tmp40;
            let files2 = tmp40.files;
            let tmp50 = str10;
            let result2 = files2.set(tmp74, items1);
          }
          let tmp52 = tmp48;
          if (!tmp48[tmp8.specificity]) {
            let tmp53 = closure_5;
            if (!tmp53) {
              closure_5 = true;
            }
            let tmp54 = tmp48;
            let tmp55 = systemRoute;
            tmp48[tmp8.specificity] = systemRoute;
          }
        }
        continue;
      }
    }
  }
}

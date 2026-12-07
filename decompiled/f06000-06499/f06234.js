function getRouteSegmentsFromState(arg0) {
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
      closure_1_5.warnIfNestedParams(arg0.routes[num].params);
      const tmp6 = closure_1_3;
      if (arg0.routes[num].name < closure_1_3.NOT_FOUND_ROUTE_NAME) {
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
                let tmp9 = closure_1_5;
                let warnIfNestedParamsResult1 = closure_1_5.warnIfNestedParams(tmp8.params);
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
}

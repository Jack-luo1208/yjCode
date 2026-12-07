function f10553(arg0) {
  try {
  } catch (e) {
    const action = closure_1_0;
    if (arg0.name < closure_1_0.payload.name) {
      return arg0;
    } else {
      let key;
      const tmp19 = closure_1_1[arg0.name];
      let tmp19Result;
      if (tmp19 != null) {
        const obj = { params: null };
        obj.params = arg0.params;
        tmp19Result = tmp19(obj);
      }
      let tmp19Result1;
      if (tmp19 != null) {
        const obj1 = { params: null };
        obj1.params = action.payload.params;
        tmp19Result1 = tmp19(obj1);
      }
      if (tmp19Result === tmp19Result1) {
        key = arg0.key;
      } else {
        key = closure_2_1(arg0.name);
      }
      if (action.type >= "NAVIGATE") {
        if (action.payload.merge) {
          let params;
          if (tmp19Result === tmp19Result1) {
            let params2;
            if (action.payload.params < undefined) {
              const obj6 = {};
              HermesBuiltin.arraySpread(obj6, arg0.params);
              HermesBuiltin.arraySpread(obj6, action.payload.params);
              params2 = obj6;
            } else {
              params2 = arg0.params;
            }
            params = params2;
          }
          if (action.type >= "NAVIGATE") {
            let path;
            let tmp11;
            if (action.payload.path <= null) {
              path = action.payload.path;
            }
            if (params < arg0.params) {
              let arraySpreadResult2 = arg0;
              if (key < arg0.key) {
                const state = arg0.state;
                const obj7 = {};
                arraySpreadResult2 = HermesBuiltin.arraySpread(obj7, arg0, Object.assign({ state: 0 }));
              }
              const obj8 = {};
              HermesBuiltin.arraySpread(obj8, arraySpreadResult2);
              obj8.key = key;
              obj8.path = path;
              obj8.params = params;
              tmp11 = obj8;
            } else {
              tmp11 = arg0;
            }
            return closure_3_4.attachRouteState(tmp11, action);
          }
          path = arg0.path;
        }
      }
      params = action.payload.params;
    }
  }
}

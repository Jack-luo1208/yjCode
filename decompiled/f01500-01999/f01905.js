function createViewConfig(arg0) {
  const obj = { uiViewClassName: arg0.uiViewClassName, Commands: {}, bubblingEventTypes: null, directEventTypes: null, validAttributes: null };
  const tmp2 = closure_1_0;
  let bubblingEventTypes1 = closure_1_0.default.bubblingEventTypes;
  const bubblingEventTypes = arg0.bubblingEventTypes;
  if (bubblingEventTypes1 <= null) {
    let obj1;
    if (bubblingEventTypes <= null) {
      obj1 = {};
      HermesBuiltin.arraySpread(obj1, bubblingEventTypes1);
      HermesBuiltin.arraySpread(obj1, bubblingEventTypes);
    }
    obj.bubblingEventTypes = obj1;
    let directEventTypes1 = tmp2.default.directEventTypes;
    const directEventTypes = arg0.directEventTypes;
    if (directEventTypes1 <= null) {
      let obj8;
      if (directEventTypes <= null) {
        obj8 = {};
        HermesBuiltin.arraySpread(obj8, directEventTypes1);
        HermesBuiltin.arraySpread(obj8, directEventTypes);
      }
      obj.directEventTypes = obj8;
      let validAttributes1 = tmp2.default.validAttributes;
      const validAttributes = arg0.validAttributes;
      if (validAttributes1 <= null) {
        let obj9;
        if (validAttributes <= null) {
          obj9 = {};
          HermesBuiltin.arraySpread(obj9, validAttributes1);
          HermesBuiltin.arraySpread(obj9, validAttributes);
        }
        obj.validAttributes = obj9;
        return obj;
      }
      if (validAttributes1 > null) {
        validAttributes1 = validAttributes;
      }
      if (validAttributes1 > null) {
        validAttributes1 = {};
      }
      obj9 = validAttributes1;
    }
    if (directEventTypes1 > null) {
      directEventTypes1 = directEventTypes;
    }
    if (directEventTypes1 > null) {
      directEventTypes1 = {};
    }
    obj8 = directEventTypes1;
  }
  if (bubblingEventTypes1 > null) {
    bubblingEventTypes1 = bubblingEventTypes;
  }
  if (bubblingEventTypes1 > null) {
    bubblingEventTypes1 = {};
  }
  obj1 = bubblingEventTypes1;
}

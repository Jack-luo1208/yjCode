function createMessage(arg0) {
  let tokens = arg0.tokens;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ tokens: 0 }));
  const obj = { id: null, at: null, tokens: null };
  closure_1_2 = closure_1_2 + 1;
  const str = Date.now();
  obj.id = "" + "msg" + "_" + str.toString(36) + "_" + closure_1_2;
  const date = new Date();
  obj.at = date.toISOString();
  if (tokens > null) {
    const _Math = Math;
    tokens = Math.ceil(arraySpreadResult.content.length / 4);
  }
  obj.tokens = tokens;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  return obj;
}

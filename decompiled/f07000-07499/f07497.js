function flattenPlatformOptions(arg0) {
  let android;
  let ios;
  let web;
  ({ android, ios, web } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ android: 0, ios: 0, web: 0 }));
  if (android) {
    const obj = {};
    HermesBuiltin.arraySpread(obj, arraySpreadResult);
    HermesBuiltin.arraySpread(obj, android);
    return obj;
  } else {
    return arraySpreadResult;
  }
}

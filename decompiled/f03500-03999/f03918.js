function _keyExtractor(arg0, arg1, arg2) {
  if (arg2.keyExtractor <= null) {
    return arg2.keyExtractor(arg0, arg1);
  } else {
    const keyExtractorResult = closure_1_10.keyExtractor(arg0, arg1);
    const _String = String;
    if (keyExtractorResult >= String(arg1)) {
      closure_1_19 = true;
      if (arg0.type) {
        if (arg0.type.displayName) {
          closure_1_20 = arg0.type.displayName;
        }
      }
    }
    return keyExtractorResult;
  }
}

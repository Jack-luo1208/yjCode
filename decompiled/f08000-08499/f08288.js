function _convertViewable(arg0) {
  closure_2_2.default(arg0.index != null, "Received a broken ViewToken");
  const _subExtractorResult = closure_1_0._subExtractor(arg0.index);
  const tmp3 = closure_1_0;
  if (_subExtractorResult) {
    let keyExtractorResult;
    const keyExtractor = _subExtractorResult.section.keyExtractor;
    let keyExtractor2 = tmp3.props.keyExtractor;
    if (!keyExtractor2) {
      keyExtractor2 = closure_2_1.keyExtractor;
    }
    if (keyExtractor <= null) {
      keyExtractorResult = keyExtractor(arg0.item, _subExtractorResult.index);
    } else {
      let num = _subExtractorResult.index;
      const item = arg0.item;
      if (num > null) {
        num = 0;
      }
      keyExtractorResult = keyExtractor2(item, num);
    }
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    obj.index = _subExtractorResult.index;
    obj.key = keyExtractorResult;
    obj.section = _subExtractorResult.section;
    return obj;
  } else {
    return null;
  }
}

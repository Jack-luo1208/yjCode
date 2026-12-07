function _keyExtractor(arg0, arg1) {
  const _subExtractorResult = closure_1_0._subExtractor(arg1);
  let StringResult = _subExtractorResult && _subExtractorResult.key;
  if (!StringResult) {
    const _String = String;
    StringResult = String(arg1);
  }
  return StringResult;
}

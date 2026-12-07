function f11179() {
  let _destination;
  let _nativeTask;
  let _options;
  let _url;
  const tmp = closure_1_0;
  ({ _nativeTask, _options } = closure_1_0);
  let headers;
  const start = _nativeTask.start;
  ({ _url, _destination } = closure_1_0);
  if (_options != null) {
    headers = _options.headers;
  }
  const obj = { headers, sessionType: null, deferBackgroundSessionCompletion: null };
  const _options2 = tmp._options;
  let sessionType;
  if (_options2 != null) {
    sessionType = _options2.sessionType;
  }
  obj.sessionType = sessionType;
  const _options3 = tmp._options;
  let prop;
  if (_options3 != null) {
    prop = _options3.deferBackgroundSessionCompletion;
  }
  obj.deferBackgroundSessionCompletion = prop;
  return start(_url, _destination, obj);
}

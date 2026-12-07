function U(arg0, arg1, arg2) {
  const _readRequests = arg0._reader._readRequests;
  const arr1 = _readRequests.shift();
  arr1._chunkSteps(arg1);
}

function formatTime(arg0) {
  const date = new Date(arg0);
  if (Number.isNaN(date.getTime())) {
    return arg0;
  } else {
    const _String = String;
    const _String2 = String;
    const StringResult = String(date.getHours());
    const padStartResult = StringResult.padStart(2, "0");
    const _HermesInternal = HermesInternal;
    const StringResult1 = String(date.getMinutes());
    return "" + padStartResult + ":" + StringResult1.padStart(2, "0");
  }
}

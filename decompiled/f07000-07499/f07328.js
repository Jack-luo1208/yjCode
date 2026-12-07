function writableStream() {
  const fileSystemWritableSink = new closure_1_7.FileSystemWritableSink(super_.open(closure_1_3.FileMode.WriteOnly));
  const writableStream = new WritableStream(fileSystemWritableSink);
  return writableStream;
}

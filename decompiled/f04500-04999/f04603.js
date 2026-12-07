function enqueueBodyChunk(arg0, arg1) {
  if (!this.bodyStreamClosed) {
    if (arg0.desiredSize <= null) {
      arg0.enqueue(arg1);
    }
  }
}

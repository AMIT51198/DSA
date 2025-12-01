class PlayGround {
  
  def sortSeq(seq: Seq[(Int, Int)]): Seq[(Int, Int)] = {
    seq.sortWith((a, b) => a._2 < b._2)
  }
  
}

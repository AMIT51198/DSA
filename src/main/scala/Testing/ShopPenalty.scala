package Testing

object ShopPenalty {
  def bestClosingTime(customers: String): Int = {
    val sz = customers.length
    val penalty = Array.fill(sz)(0)
    (sz to 0).foreach(ind => {
      if (ind == sz)
        penalty(ind) = 0
      else {
        penalty(ind) =
          if (customers(ind) == 'Y') {
            penalty(ind + 1) + 1
          } else {
           penalty(ind + 1)
          }
      }
    })
    var ans = penalty(0)
    var curr = 0
    (0 to sz).foreach(ind => {
      ans = ans.min(penalty(ind) + curr)
      curr =
        if (ind < sz && customers(ind) == 'N')
          curr + 1
        else
          curr
    })

    ans
  }
}

class Solution:
    def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:


        row , col = len(matrix) , len(matrix[0])

        n = (row*col) -1
        l,r = 0,n

        # print(matrix[0][0])

        while l<=r:
            m = l+(r-l)//2

            ro = m//col
            co = m%col

            if target ==  matrix[ro][co]:
                return True
            elif target < matrix[ro][co]:
                r = m-1
            else:
                l =m+1
        return False
        
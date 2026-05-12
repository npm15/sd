#include <iostream>
#include <omp.h>

using namespace std;

int main() {

    int arr[8] = {10,20,30,40,50,60,70,80};

    int n = 8;

    int total_sum = 0;

    // Set number of threads
    omp_set_num_threads(4);

    #pragma omp parallel
    {
        int id = omp_get_thread_num();

        int num_threads = omp_get_num_threads();

        int local_sum = 0;

        int chunk = n / num_threads;

        int start = id * chunk;

        int end;

        if(id == num_threads - 1)
            end = n;
        else
            end = start + chunk;

        for(int i = start; i < end; i++) {

            local_sum += arr[i];
        }

        #pragma omp critical
        {
            cout << "\nThread "
                 << id
                 << " handles elements: ";

            for(int i = start; i < end; i++) {

                cout << arr[i] << " ";
            }

            cout << "\nThread "
                 << id
                 << " partial sum = "
                 << local_sum << endl;
        }

        #pragma omp atomic
        total_sum += local_sum;
    }

    cout << "\nFinal Sum = "
         << total_sum << endl;

    return 0;
}






// Compile it using:

//     g++ main.cpp -fopenmp -o main

// Run it using:
//     ./main

//     sudo apt update
//     sudo apt install g++


// omp.h: No such file or directory, install OpenMP support using:

//     sudo apt install libomp-dev

//     If you get permission denied while running, use:
//     chmod +x main
